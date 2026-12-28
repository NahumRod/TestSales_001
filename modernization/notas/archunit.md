# Fase 3, paso 4 — ArchUnit: configuraciones manuales

Fecha: 2026-12-28 · Rama: `modernize/2026-12-28-2`

La prueba se copió tal cual desde `standard/archunit/ArquitecturaEstandarTest.java`,
sustituyendo `REEMPLAZAR_PAQUETE` por `com.tano.sales`. Dos ajustes no cubiertos
por la receta del kit:

- `pom.xml`: `com.tngtech.archunit:archunit-junit5` con versión explícita
  `1.4.1`. El parent `spring-boot-starter-parent:3.4.4` no gestiona la versión
  de ArchUnit, así que sin versión el build ni siquiera lee el POM.
- `src/test/resources/archunit.properties`:
  - `freeze.store.default.allowStoreCreation=true`: ArchUnit 1.4.1 no crea la
    tienda de violaciones congeladas por defecto.
  - `archRule.failOnEmptyShould=false`: el legado aún no tiene paquetes
    `..adapters.in..` / `..adapters.out..` (usa `application/` e
    `infrastructure/`), por lo que la regla `entradaNoUsaSalida` no tiene
    clases que comprobar y fallaría por "empty should" en vez de congelarse.
    La regla se activa de verdad en la fase 5 (`modularizar`).

Resultado: las 6 reglas pasan congeladas (`./mvnw -B verify`, Java 17:
27 pruebas, 0 fallos; la tienda queda en `archunit_store/`). Violaciones
congeladas: `dominioPuro` 4 (los 4 `*ServiceImpl` con `@Service`),
`dtosRecord` 8 (los 8 DTO `class`), las demás 0.

`kit learn add` no aplica aquí: exige un paso del catálogo (`catalog/steps/`)
y el paso 4 de la fase 3 no es un paso del catálogo (fases 4 y 5). Queda
documentado solo en esta nota, como en la fase 1.
