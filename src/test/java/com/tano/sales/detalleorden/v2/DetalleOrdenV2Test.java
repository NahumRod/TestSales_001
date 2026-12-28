package com.tano.sales.detalleorden.v2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DetalleOrdenV2Test {
  private static long detalleId;

  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
  private static String baseUrl;

  record Result(int status, String contentType, String body) {}

  private static Result request(String method, String path, String body) throws Exception {
    HttpRequest.Builder builder =
        HttpRequest.newBuilder(URI.create(baseUrl + path))
            .method(
                method,
                body == null
                    ? HttpRequest.BodyPublishers.noBody()
                    : HttpRequest.BodyPublishers.ofString(body));
    if (body != null) {
      builder.header("Content-Type", "application/json");
    }
    HttpResponse<String> response =
        HTTP_CLIENT.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    return new Result(
        response.statusCode(),
        response.headers().firstValue("Content-Type").orElse(""),
        response.body());
  }

  private static Result post(String path, String body) throws Exception {
    return request("POST", path, body);
  }

  private static Result put(String path, String body) throws Exception {
    return request("PUT", path, body);
  }

  private static Result get(String path) throws Exception {
    return request("GET", path, null);
  }

  private static Result delete(String path) throws Exception {
    return request("DELETE", path, null);
  }

  private static JsonNode json(Result result) throws Exception {
    return OBJECT_MAPPER.readTree(result.body());
  }

  @BeforeAll
  static void initBaseUrl(@LocalServerPort int port) {
    baseUrl = "http://localhost:" + port;
  }

  @BeforeAll
  static void setUp(@LocalServerPort int port) throws Exception {
    baseUrl = "http://localhost:" + port;
    String clienteBody =
        """
        {"firstName":"María","lastName":"Suárez","gender":"F","dateOfBirth":"1992-07-04",
         "email":"v2.detalle-cliente@example.com","phone":"555-0301",
         "address":{"street":"Calle Luna 55","city":"Córdoba","postalCode":"5000","country":"Argentina"},
         "maritalStatus":"Soltero","annualIncome":15000.00,"active":"S","customerType":"Minorista",
         "comments":"Cliente de prueba v2","loyaltyPoints":5,"riskLevel":"Bajo","createdBy":"admin"}\
        """;
    Result clienteResponse = post("/v2/clientes", clienteBody);
    assertEquals(200, clienteResponse.status());
    long clienteId = json(clienteResponse).at("/data/customer/id").asLong();

    String ordenBody =
        """
        {"customerId":%d,"orderDate":"2026-02-01","status":"Pendiente","total":39.98,
         "paymentMethod":"Tarjeta","notes":"Orden de prueba v2","createdBy":"admin"}\
        """
            .formatted(clienteId);
    Result ordenResponse = post("/v2/ordenes", ordenBody);
    assertEquals(200, ordenResponse.status());
    long ordenId = json(ordenResponse).at("/data/order/id").asLong();

    String productoBody =
        """
        {"name":"Mouse óptico","description":"Mouse USB de prueba v2","unitPrice":19.99,
         "category":"Periféricos","stock":20,"status":"A","createdBy":"admin"}\
        """;
    Result productoResponse = post("/v2/productos", productoBody);
    assertEquals(200, productoResponse.status());
    long productoId = json(productoResponse).at("/data/product/id").asLong();

    String body =
        """
        {"orderId":%d,"productId":%d,"quantity":2,"unitPrice":19.99,"createdBy":"admin"}\
        """
            .formatted(ordenId, productoId);
    Result response = post("/v2/detalleorden", body);
    assertEquals(200, response.status());
    JsonNode json = json(response);
    assertEquals(2, json.at("/data/orderDetail/quantity").asInt());
    assertEquals(1, json.at("/meta/total").asInt());
    detalleId = json.at("/data/orderDetail/id").asLong();
  }

  @Test
  @Order(1)
  void getByIdDevuelveSobre() throws Exception {
    Result response = get("/v2/detalleorden/" + detalleId);
    assertEquals(200, response.status());
    JsonNode json = json(response);
    assertTrue(json.at("/data/orderDetail/unitPrice").asDouble() == 19.99);
    assertEquals(1, json.at("/meta/total").asInt());
  }

  @Test
  @Order(2)
  void inexistenteDevuelveProblemDetail() throws Exception {
    Result response = get("/v2/detalleorden/999999");
    assertEquals(404, response.status());
    assertTrue(response.contentType().contains("application/problem+json"));
    JsonNode json = json(response);
    assertEquals(404, json.at("/status").asInt());
    assertTrue(json.at("/detail").asText().contains("DetalleOrden not found with id: 999999"));
  }

  @Test
  @Order(3)
  void deleteElimina() throws Exception {
    assertEquals(204, delete("/v2/detalleorden/" + detalleId).status());
    assertEquals(404, get("/v2/detalleorden/" + detalleId).status());
  }
}
