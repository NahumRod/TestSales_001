# 1. Partir en tres capas y dejar la instancia `api` sin base de datos

- Estado: propuesta
- Fecha: 2026-12-28
- Fase y paso: 3 / arquitectura objetivo; se ejecuta en la fase 5 (`extraer-capa-datos`, `api-a-sdk-datos`, `modularizar`)

## Contexto y problema

El legado es un monolito Spring Boot con JPA directo: cada módulo
(`cliente`, `orden`, `producto`, `detalleorden`) expone REST y persiste con
`JpaRepository` sobre cuatro tablas (`CLIENTES`, `ORDENES`, `PRODUCTOS`,
`DETALLE_ORDEN`). El estándar (`standard/architecture.md`) exige tres capas:
solo la capa de datos (y un eventual `cron`, inexistente aquí) tocan la base;
todo lo demás pasa por REST. Las reglas ARQ-01 y ARQ-03 y la regla ArchUnit
`InstanciaApiSinBaseTest` lo hacen comprobable.

## Opciones consideradas

1. Subir versiones (Java 25, Spring Boot 4.2) manteniendo JPA en la misma
   aplicación.
2. Extraer la capa de datos como repo compartido por la base y mover la
   persistencia de la `api` a su SDK, como manda el estándar.

## Decisión

Opción 2 porque es la única que cumple ARQ-03 (la `api` sin datasource ni
JDBC/JPA) y deja la capa de datos reutilizable y auditable por PR. La `api`
conserva los casos de uso y habla con la capa de datos solo por REST.

## Consecuencias

- Buenas: cada consulta tiene trazabilidad (`traceparent`) y la información se
  reutiliza en varias APIs; el esquema se versiona con Flyway en un solo
  lugar.
- Malas: se añade un salto de red y un repo nuevo por crear (hoy no hay
  `datasources.yaml` ni repo de datos); las operaciones de varias escrituras
  atómicas deberán modelarse como SP en la capa de datos cuando aparezcan
  (hoy no hay ninguna).
- Si cambia una salida del golden master: no cambia. El cambio de
  persistencia es interno; `/v1` debe seguir igual que el golden master de la
  fase 2, y la fase 5 lo verifica contra él.
