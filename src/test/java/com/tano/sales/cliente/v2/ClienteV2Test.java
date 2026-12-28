package com.tano.sales.cliente.v2;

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
class ClienteV2Test {
  private static long clienteId;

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
    String body =
        """
        {"firstName":"Ana","lastName":"Pérez","gender":"F","dateOfBirth":"1990-05-20",
         "email":"v2.cliente@example.com","phone":"555-0101",
         "address":{"street":"Calle Falsa 123","city":"Córdoba","postalCode":"5000","country":"Argentina"},
         "maritalStatus":"Casado","annualIncome":12345.67,"active":"S","customerType":"Minorista",
         "comments":"Cliente habitual","loyaltyPoints":100,"riskLevel":"Bajo","createdBy":"admin"}\
        """;
    Result response = post("/v2/clientes", body);
    assertEquals(200, response.status());
    JsonNode json = OBJECT_MAPPER.readTree(response.body());
    assertEquals("Ana", json.at("/data/customer/firstName").asText());
    assertEquals("Córdoba", json.at("/data/customer/address/city").asText());
    assertEquals(1, json.at("/meta/total").asInt());
    clienteId = json.at("/data/customer/id").asLong();
  }

  @Test
  @Order(1)
  void getByIdDevuelveSobre() throws Exception {
    Result response = get("/v2/clientes/" + clienteId);
    assertEquals(200, response.status());
    JsonNode json = json(response);
    assertEquals("v2.cliente@example.com", json.at("/data/customer/email").asText());
    assertEquals("Córdoba", json.at("/data/customer/address/city").asText());
    assertEquals(1, json.at("/meta/total").asInt());
  }

  @Test
  @Order(2)
  void getAllDevuelveListaConMeta() throws Exception {
    Result response = get("/v2/clientes");
    assertEquals(200, response.status());
    JsonNode json = json(response);
    assertTrue(json.at("/data").isArray());
    assertTrue(json.at("/meta/total").asInt() >= 1);
  }

  @Test
  @Order(3)
  void updateActualiza() throws Exception {
    String body =
        """
        {"firstName":"Ana María","lastName":"Pérez","gender":"F","dateOfBirth":"1990-05-20",
         "email":"v2.cliente@example.com","phone":"555-0102",
         "address":{"street":"Calle Falsa 123","city":"Córdoba","postalCode":"5000","country":"Argentina"},
         "maritalStatus":"Casado","annualIncome":13000.00,"active":"S","customerType":"Minorista",
         "comments":"Actualizado","loyaltyPoints":110,"riskLevel":"Bajo","createdBy":"admin"}\
        """;
    Result response = put("/v2/clientes/" + clienteId, body);
    assertEquals(200, response.status());
    assertEquals("Ana María", json(response).at("/data/customer/firstName").asText());
  }

  @Test
  @Order(4)
  void inexistenteDevuelveProblemDetail() throws Exception {
    Result response = get("/v2/clientes/999999");
    assertEquals(404, response.status());
    assertTrue(response.contentType().contains("application/problem+json"));
    JsonNode json = json(response);
    assertEquals(404, json.at("/status").asInt());
    assertTrue(json.at("/detail").asText().contains("Cliente not found with id: 999999"));
  }

  @Test
  @Order(5)
  void deleteElimina() throws Exception {
    assertEquals(204, delete("/v2/clientes/" + clienteId).status());
    assertEquals(404, get("/v2/clientes/" + clienteId).status());
  }
}
