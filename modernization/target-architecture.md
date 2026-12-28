# Arquitectura objetivo: sales

Sigue `standard/architecture.md`. Punto de partida: Maven, Java 17 y Spring
Boot 3.4.4 con JPA directo en un solo módulo (`com.tano.sales`, arquetipo A).
Destino (`run.yaml`): Java 25 y Spring Boot 4.2. No hay jobs programados
(`jobs: false`, sin `@Scheduled`), ni stored procedures, ni SDKs pedidos
(`sdks: []`): no se crea instancia `cron` ni se generan SDKs.

## Contenedores (C4 nivel 2)

```mermaid
flowchart TB
  subgraph C3["Capa 3 · Consumidores"]
    CLI["Clientes externos<br/>REST directo, sin SDK generado"]
  end
  subgraph C2["Capa 2 · Negocio (este repo)"]
    API["Instancia api<br/>/v1 y /v2, casos de uso<br/>Persistencia: SDK de datos"]
  end
  subgraph C1["Capa 1 · Datos (repo compartido por base)"]
    DATA["API de datos<br/>Tablas por REST, paginado"]
  end
  DB[("Base de datos")]
  CLI -->|REST con traceparent| API
  API -->|REST con SDK de datos| DATA
  DATA -->|JDBC| DB
```

No hay instancia `cron`: el detector no encontró jobs (`jobs: false`) y el
plan no incluye `separar-cron`. Si aparece un job en fases posteriores, se
agrega como instancia nueva con JDBC directo, sin tocar la `api`.

## Repositorios resultantes

| Capa | Repo | Nuevo o PR | Instancias |
| --- | --- | --- | --- |
| 1. Datos | Repo compartido por la base de datos (aún no existe: no hay `datasources.yaml`) | Nuevo | API de datos (JDBC, Flyway) |
| 2. Negocio | Este repo, `com.tano:sales` | Evolución del repo actual | `api` (sin datasource ni JDBC/JPA) |
| 3. Consumidores | Fuera del kit | — | Ninguno: `sdks: []`, los clientes consumen REST directo |

## Módulos de la capa de negocio

Monolito modular por dominio bajo `com.tano.sales.<modulo>`, hexagonal dentro
de cada módulo: `domain` sin Spring, JPA ni Jackson; `application` con casos
de uso y puertos; `adapters.in` con controladores REST; `adapters.out` con la
persistencia vía SDK de datos. Hoy el código está organizado por módulo pero
con `application/` e `infrastructure/`; la fase 5 (`modularizar`) lo pasa a
`domain` / `application` / `adapters.in` / `adapters.out`.

| Módulo | Casos de uso | Puertos de salida |
| --- | --- | --- |
| `cliente` | Crear, actualizar, consultar por id, listar y eliminar clientes (5 flujos, prioridad 1) | `ClienteDatosPort` → SDK de datos sobre `CLIENTES` |
| `orden` | Crear, actualizar, consultar por id, listar y eliminar órdenes (5 flujos, prioridad 1) | `OrdenDatosPort` → SDK de datos sobre `ORDENES`; lectura del cliente vía la API pública del módulo `cliente` |
| `producto` | Crear, actualizar, consultar por id, listar y eliminar productos (5 flujos, prioridad 1) | `ProductoDatosPort` → SDK de datos sobre `PRODUCTOS` |
| `detalleorden` | Crear, actualizar, consultar por id, listar y eliminar detalles de orden (5 flujos, prioridad 1) | `DetalleOrdenDatosPort` → SDK de datos sobre `DETALLE_ORDEN`; lectura de orden y producto vía las APIs públicas de `orden` y `producto` |

El contrato `/v1` se publica primero tal cual responde el legado (golden
master de la fase 2: 25 flujos) y `/v2` se agrega después, con sobre
`data`/`meta` y errores `application/problem+json` (RFC 9457). Sin cambios
incompatibles dentro de una versión.

## Endpoints de la capa de datos

Una colección por tabla, con las cinco operaciones CRUD del legado y listas
paginadas. No hay SPs (`sps: []` en los 25 flujos) ni reglas de negocio en
esta capa. Los nombres de tabla siguen `flows.yaml` (la entidad JPA hoy usa
`@Table(name = "clientes")`, etc.); la correspondencia se fija al crear el
repo de datos con Flyway.

| Endpoint | Tabla o SP | Ya existe |
| --- | --- | --- |
| `POST /v1/clientes`, `PUT /v1/clientes/{id}`, `GET /v1/clientes` (paginado), `GET /v1/clientes/{id}`, `DELETE /v1/clientes/{id}` | `CLIENTES` | No: hoy la API de negocio accede con JPA; la capa de datos es nueva |
| `POST /v1/ordenes`, `PUT /v1/ordenes/{id}`, `GET /v1/ordenes` (paginado), `GET /v1/ordenes/{id}`, `DELETE /v1/ordenes/{id}` | `ORDENES` | No: hoy la API de negocio accede con JPA; la capa de datos es nueva |
| `POST /v1/productos`, `PUT /v1/productos/{id}`, `GET /v1/productos` (paginado), `GET /v1/productos/{id}`, `DELETE /v1/productos/{id}` | `PRODUCTOS` | No: hoy la API de negocio accede con JPA; la capa de datos es nueva |
| `POST /v1/detalleorden`, `PUT /v1/detalleorden/{id}`, `GET /v1/detalleorden` (paginado), `GET /v1/detalleorden/{id}`, `DELETE /v1/detalleorden/{id}` | `DETALLE_ORDEN` | No: hoy la API de negocio accede con JPA; la capa de datos es nueva |

## Violaciones congeladas

De `ArquitecturaEstandarTest` (fase 3, paso 4), tienda en `archunit_store/`;
la fase 5 las lleva a cero y quita el congelamiento:

| Regla | Violaciones congeladas |
| --- | --- |
| `sinCiclos` (sin ciclos entre módulos) | 0 |
| `dominioPuro` (`domain` sin Spring, JPA, Jackson ni `adapters`) | 4 (los 4 `*ServiceImpl` anotados con `@Service`) |
| `entradaNoUsaSalida` (`adapters.in` no usa `adapters.out`) | 0 (vacía: aún no existen esos paquetes; se activa en `modularizar`) |
| `sinJavaxEe` | 0 |
| `sinInyeccionPorCampo` | 0 |
| `dtosRecord` (DTOs como `record`) | 8 (los 8 DTO `class` de los 4 módulos) |
| **Total** | **12** |
