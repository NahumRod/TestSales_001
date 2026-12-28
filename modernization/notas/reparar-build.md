# Reparación manual del legado para la fase 2 (red de seguridad)

Fecha: 2026-12-28 · Commit: `b8095e3` · Rama: `modernize/2026-12-28-2`

La fase 2 exige capturar el golden master sobre la versión original, así que el
legado (Spring Boot 3.4.4 / Java 17, sin migrar todavía) tuvo que compilar,
arrancar y pasar su suite sin cambiar el comportamiento intencional. Estas
correcciones se hicieron a mano, antes de migrar a Java 25 / Boot 4.2, y se
registran con `kit learn add --paso reparar-build` (paso del catálogo de la
fase 4; `check-phase . 2` no exige `notas/` ni `aprendizajes.yaml`, pero la
consigna de la ejecución sí lo pide).

## Compilación

- Imports y tipos ausentes: proyecciones en `ClienteSpiAdapter` /
  `ProductoSpiAdapter`; `Orden`/`Producto` en la entidad `DetalleOrden`;
  `Cliente` en la entidad `Orden`.
- `OrdenServiceImpl.save/update` devolvían el tipo equivocado: ahora devuelven
  `OrdenResponseDto` (fully-qualified) y `OrdenConfig` pasa
  `(ordenMapper, ordenRepository)`.
- Documentación Swagger rota: `OrdenDocumentation` (fechas `void` → `String`
  con valor por defecto, métodos `void` de `OrdenControllerDocs` → `String`),
  `ProductoDocumentation` (sin `extends` ni `@Override`) y
  `ClienteDocumentation` (segundo controlador duplicado sin
  `@RestController`/`@RequestMapping`/`@GetMapping`/`@PostMapping`/
  `@PutMapping`/`@DeleteMapping`).
- `DetalleOrdenServiceTest` estaba fuera de `src/test/java` y esperaba tipos
  de entidad: se movió a `src/test/java` y las expectativas se corrigieron a
  las proyecciones reales, sin tocar las aserciones de fondo.
- `pom.xml`: bloque `maven-compiler-plugin` con `annotationProcessorPaths`
  para `mapstruct-processor`; sin esto no se generaban los `*MapperImpl`.

## Runtime (arrancar y responder)

- Proyecciones con tipos incompatibles con las entidades: `fechaNacimiento`
  y `fechaRegistro` (`ClienteProjection`) y `fechaOrden` (`OrdenProjection`)
  pasaron de `java.util.Date` a `java.time.LocalDate`.
- IDs foráneos en proyecciones con `@Value("#{target.cliente.clienteId}")`
  (`OrdenProjection.getClienteId`) y `@Value("#{target.orden.ordenId}")` /
  `@Value("#{target.producto.productoId}")` (`DetalleOrdenProjection`).
- Los 4 métodos `findProjectionById`/`findAllProjections` llevaban consultas
  sin `@Query` y no se ejecutaban: ahora JPQL explícita
  (`SELECT c FROM Cliente c WHERE c.clienteId = :id`, análogo por entidad)
  con `@Param("id")`.
- Mappers: `OrdenMapper` mapea `cliente.clienteId` → `clienteId` (y `ignore`
  en `cliente` al volver a entidad); `DetalleOrdenMapper` mapea
  `orden.ordenId` / `producto.productoId` y hace `ignore` en
  `orden`/`producto`/`subtotal` al volver a entidad.
- Adapters: `OrdenSpiAdapter` inyecta `ClienteRepository` y
  `DetalleOrdenSpiAdapter` inyecta `OrdenRepository` + `ProductoRepository`;
  resuelven la FK en `save`/`update` y lanzan `OrdenNotFoundException` /
  `DetalleOrdenNotFoundException` si el id no existe (misma excepción y
  mensaje que el resto de la app). `OrdenConfig` / `DetalleOrdenConfig`
  actualizados.
- Datasource: no había configuración ni driver; se añadió H2 en tiempo de
  ejecución en `pom.xml` y en `application.properties` una base H2 en memoria
  (`create-drop`), para que la app arranque en la captura del golden master.
- `DetalleOrdenServiceTest` fallaba 5/5: `@ExtendWith(SpringExtension.class)`
  rompía la inyección de Mockito (`@InjectMocks` quedaba sin stubbear). Se
  quitó la anotación y sus imports, sin tocar aserciones.

## Resultado

`./mvnw -B verify`: BUILD SUCCESS, 21 pruebas, 0 fallos. El golden master
(`kit golden capture` + `kit golden verify`) reproduce 33/33 casos.

## Fase 4 — bit de ejecución de `mvnw`

Al re-ejecutar el paso en la fase 4, `./mvnw` fallaba con
`Permission denied` (error 13): el wrapper estaba versionado con modo
`100644` en git. Corrección manual: `chmod +x mvnw` (cambio de modo
`100644` → `100755`), sin tocar el contenido del script. Verificado con
`kit step complete . reparar-build` (build y pruebas en verde con JDK 17).
