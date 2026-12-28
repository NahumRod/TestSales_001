# Análisis: sales

Commit analizado: b52a1cf · Fecha: 2026-12-28 · Arquetipo: A

## Resumen

`sales` es una API REST CRUD de ventas con cuatro recursos —clientes, órdenes,
productos y detalle de orden— organizada en un único módulo Maven con puertos y
adapters por recurso. Parte de Java 17 y Spring Boot 3.4.4, frente al objetivo
de la ejecución (Java 25 y Spring Boot 4.2), y en la fase 0 no compilaba
(`state.yaml: compila: false`), por lo que cualquier migración arranca sin una
base verde. La lógica de negocio es mínima: los servicios solo delegan en su
puerto SPI y los adapters mapean con MapStruct y persisten con `JpaRepository`
simples; además, `DetalleOrden` importa entidades de paquetes que no existen en
el repositorio, lo que impide compilar aunque el resto del código sea válido.
No hay jobs, procedimientos almacenados ni queries nativas: todo el acceso a
datos pasa por JPA.

## Inventario

| Dato | Valor |
| --- | --- |
| Build / Java / framework | Maven (wrapper), Java 17, Spring Boot 3.4.4 (parent), JPA/Hibernate, MapStruct 1.5.5.Final, springdoc 2.1.0 |
| Módulos y LOC | 1 módulo: `com.tano:sales` (jar), 5075 LOC Java (`src/main` 4886 + `src/test` 189) |
| Dependencias | 102 distintas según `mvn dependency:tree` (offline), registradas en `modernization/inventory.yaml` |
| Cobertura actual | No medida: no se corrió JaCoCo en esta fase |
| CVEs altas o críticas | No escaneadas: no se corrió OWASP Dependency-Check ni CycloneDX en esta fase |
| Estado de compilación | No compila (`compila: false` en la fase 0) |

## Flujos que ve el usuario (prioridad 1)

| Flujo | Endpoint o pantalla | Tablas y SPs |
| --- | --- | --- |
| post | POST / | bd:CLIENTES |
| put-id | PUT /{id} | bd:CLIENTES |
| get-id | GET /{id} | bd:CLIENTES |
| get | GET / | bd:CLIENTES |
| delete-id | DELETE /{id} | bd:CLIENTES |
| post-clientes | POST /clientes | bd:CLIENTES |
| put-clientes-id | PUT /clientes/{id} | bd:CLIENTES |
| get-clientes-id | GET /clientes/{id} | bd:CLIENTES |
| get-clientes | GET /clientes | bd:CLIENTES |
| delete-clientes-id | DELETE /clientes/{id} | bd:CLIENTES |
| post-ordenes | POST /ordenes | bd:ORDENES |
| put-ordenes-id | PUT /ordenes/{id} | bd:ORDENES |
| get-ordenes-id | GET /ordenes/{id} | bd:ORDENES |
| get-ordenes | GET /ordenes | bd:ORDENES |
| delete-ordenes-id | DELETE /ordenes/{id} | bd:ORDENES |
| post-productos | POST /productos | bd:PRODUCTOS |
| put-productos-id | PUT /productos/{id} | bd:PRODUCTOS |
| get-productos-id | GET /productos/{id} | bd:PRODUCTOS |
| get-productos | GET /productos | bd:PRODUCTOS |
| delete-productos-id | DELETE /productos/{id} | bd:PRODUCTOS |
| post-detalleorden | POST /detalleorden | bd:DETALLE_ORDEN |
| put-detalleorden-id | PUT /detalleorden/{id} | bd:DETALLE_ORDEN |
| get-detalleorden-id | GET /detalleorden/{id} | bd:DETALLE_ORDEN |
| get-detalleorden | GET /detalleorden | bd:DETALLE_ORDEN |
| delete-detalleorden-id | DELETE /detalleorden/{id} | bd:DETALLE_ORDEN |

Los cinco primeros flujos son los de la interfaz `ClienteControllerDefinition`
bajo la raíz; el resto son los CRUD bajo `/clientes`, `/ordenes`, `/productos` y
`/detalleorden`. Ningún flujo usa SPs. La tabla de cada flujo se completó a mano
en `modernization/flows.yaml` (ver `modernization/notas/01-analisis.md`).

## Matriz CRUD

| Tabla | Proceso | C | R | U | D |
| --- | --- | --- | --- | --- | --- |
| bd:CLIENTES | Cliente (POST/PUT/GET/DELETE en `/` y `/clientes`) | Sí | Sí | Sí | Sí |
| bd:ORDENES | Orden (CRUD en `/ordenes`) | Sí | Sí | Sí | Sí |
| bd:PRODUCTOS | Producto (CRUD en `/productos`) | Sí | Sí | Sí | Sí |
| bd:DETALLE_ORDEN | DetalleOrden (CRUD en `/detalleorden`) | Sí | Sí | Sí | Sí |

Relaciones: `Orden` referencia a `Cliente` (`ManyToOne` obligatorio, `cliente_id`);
`DetalleOrden` referencia a `Orden` y a `Producto` (`ManyToOne` perezosos y
obligatorios) y su `subtotal` es una columna no insertable ni actualizable.
`Cliente.email` es único y not null; `Orden.estado` vale por defecto "Pendiente" y
`Producto.estado` por defecto "A".

## SPs con reglas de negocio

No se detectaron procedimientos almacenados ni jobs: no hay `@Scheduled`,
`StoredProcedure`, `CallableStatement` ni `nativeQuery` en el código, no existe
`datasources.yaml` y por tanto no se generó `sp-migration.yaml`. No hay reglas de
negocio en la base de datos que migrar.

| SP | Sugerencia | Flujos que dependen | Esfuerzo |
| --- | --- | --- | --- |
| — | — | — | — |

## Deuda priorizada

1. `DetalleOrden` importa `com.tano.sales.ordenes...Ordenes` y `com.tano.sales.productos...Productos`, paquetes y clases inexistentes en el repositorio: impide compilar. — impacto alto, esfuerzo bajo.
2. El proyecto no compila en la fase 0 (`compila: false`): sin una base verde no se puede validar ninguna migración posterior. — impacto alto, esfuerzo medio.
3. Pruebas vacías o fuera de lugar: `ClienteTest`, `OrdenTest` y `ProductoTest` solo contienen TODOs y `DetalleOrdenServiceTest` vive en `src/main` en vez de `src/test`. — impacto alto, esfuerzo medio.
4. Los `*ServiceImpl` solo delegan en el puerto SPI, sin mapeo, validación ni reglas de negocio; los adapters concentran la persistencia. — impacto medio, esfuerzo medio.
5. Sin datasource configurado: `application.properties` solo define `spring.application.name=sales`; no se sabe contra qué base se ejecuta ni si se genera el esquema. — impacto medio, esfuerzo bajo.
6. Versiones desactualizadas frente al objetivo: Java 17 / Spring Boot 3.4.4 / MapStruct 1.5.5.Final / springdoc 2.1.0, contra Java 25 y Spring Boot 4.2. — impacto medio, esfuerzo alto.
7. Cobertura y CVEs no medidas en esta fase (sin JaCoCo, OWASP Dependency-Check ni CycloneDX): el riesgo de seguridad no está cuantificado. — impacto medio, esfuerzo bajo.

## C4 actual

```mermaid
flowchart TB
    ClienteHTTP["Cliente HTTP"]
    Controladores["Controladores REST<br/>(Cliente, Orden, Producto, DetalleOrden)"]
    Servicios["Servicios<br/>(*ServiceImpl: solo delegan)"]
    PuertosSPI["Puertos SPI<br/>(*SpiPort)"]
    Adapters["Adapters<br/>(*SpiAdapter + MapStruct)"]
    Repositorios["Repositorios JPA<br/>(*Repository, JpaRepository)"]
    BD["Base de datos<br/>CLIENTES · ORDENES · PRODUCTOS · DETALLE_ORDEN"]
    ClienteHTTP --> Controladores
    Controladores --> Servicios
    Servicios --> PuertosSPI
    PuertosSPI --> Adapters
    Adapters --> Repositorios
    Repositorios --> BD
```
