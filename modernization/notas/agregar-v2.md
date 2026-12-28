# agregar-v2 — correcciones manuales

## Vistas v2 anidadas
Las `*V2View` se generaron inicialmente planas (campos sueltos en `data`).
Eso contradice los mapeos en `modernization/mapeos/*.yaml` y el estándar
`api-contract.md` (ej. `data.customer`). Se reescribieron como wrappers con
registro anidado: `ClienteV2View(Customer customer)`,
`OrdenV2View(Order order)`, `ProductoV2View(Product product)` y
`DetalleOrdenV2View(OrderDetail orderDetail)`. Los controladores no cambiaron
(usan `View.from(...)`).

## Pruebas v2 sin TestRestTemplate / Jackson 2
Spring Boot 4.2 eliminó `org.springframework.boot.test.web.client` y Jackson 2
pasó a `tools.jackson.databind`. Las pruebas v2 se reescribieron con el cliente
HTTP JDK (`java.net.http`) + Jackson 3 (`tools.jackson.databind.{ObjectMapper,
JsonNode}`), helpers `static` `request/post/put/get/delete` que devuelven
`Result(int status, String contentType, String body)`, y
`@TestMethodOrder(MethodOrderer.OrderAnnotation.class)` (JUnit 6.1.3 ya no
expone `Ordered`). Las aserciones verifican el sobre `data.*`/`meta`, 404 RFC 9457
(`application/problem+json` + `detail`) y DELETE 204 seguido de GET 404.
