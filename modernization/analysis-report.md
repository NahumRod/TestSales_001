# Análisis: TestSales_001 (sales)

Commit analizado: bc8ab0a · Fecha: 2026-12-28 · Arquetipo: A

## Resumen

El sistema es una API REST de ventas (`com.tano:sales`) organizada en cuatro
recursos CRUD —clientes, órdenes, productos y detalle de orden— con una
arquitectura por puertos y adaptadores sobre Spring Boot 3.4.4 y Java 17,
aunque la ejecución de modernización apunta a Java 25 y Spring Boot 4.2. El
código no compila en su estado actual por imports rotos en las entidades y
en dos adaptadores, y la configuración no declara datasource ni driver JDBC,
de modo que la persistencia JPA no está cableada de forma comprobable. La
cobertura y las CVEs quedaron sin medir: la compilación fallida impidió
JaCoCo y la descarga de la base NVD de OWASP Dependency-Check no terminó.
La base de conocimiento extraída (412 elementos y 146 relaciones antes del
completado manual) confirma un sistema pequeño y homogéneo, sin jobs ni
procedimientos almacenados, por lo que el riesgo de modernización está
concentrado en la corrección de la compilación y en la migración del stack,
no en la lógica de negocio.

## Inventario

| Dato | Valor |
| --- | --- |
| Build / Java / framework | Maven (wrapper), Java 17, Spring Boot 3.4.4 (spring-boot-starter-web, data-jpa, validation, test; springdoc-openapi 2.1.0; MapStruct 1.5.5) |
| Módulos y LOC | 1 módulo: `com.tano:sales`; 2368 LOC en 78 archivos Java (main: 2274; test: 94) |
| Dependencias | 102 dependencias resueltas (`modernization/dependency-tree.txt`); SBOM CycloneDX 1.4 con 76 componentes (`modernization/bom.json`) |
| Cobertura actual | Desconocida (`null`): `mvn test` no compila por los imports rotos; no se pudo ejecutar JaCoCo |
| CVEs altas o críticas | Desconocidas: OWASP Dependency-Check 12.0.0 quedó descargando la base NVD (~7% al expirar el plazo de 90 s) y no generó informe; no se inventan cifras |

## Flujos que ve el usuario (prioridad 1)

| Flujo | Endpoint o pantalla | Tablas y SPs |
| --- | --- | --- |
| post-clientes | POST /clientes | CLIENTES |
| put-clientes-id | PUT /clientes/{id} | CLIENTES |
| get-clientes-id | GET /clientes/{id} | CLIENTES |
| get-clientes | GET /clientes | CLIENTES |
| delete-clientes-id | DELETE /clientes/{id} | CLIENTES |
| post-ordenes | POST /ordenes | ORDENES |
| put-ordenes-id | PUT /ordenes/{id} | ORDENES |
| get-ordenes-id | GET /ordenes/{id} | ORDENES |
| get-ordenes | GET /ordenes | ORDENES |
| delete-ordenes-id | DELETE /ordenes/{id} | ORDENES |
| post-productos | POST /productos | PRODUCTOS |
| put-productos-id | PUT /productos/{id} | PRODUCTOS |
| get-productos-id | GET /productos/{id} | PRODUCTOS |
| get-productos | GET /productos | PRODUCTOS |
| delete-productos-id | DELETE /productos/{id} | PRODUCTOS |
| post-detalleorden | POST /detalleorden | DETALLE_ORDEN |
| put-detalleorden-id | PUT /detalleorden/{id} | DETALLE_ORDEN |
| get-detalleorden-id | GET /detalleorden/{id} | DETALLE_ORDEN |
| get-detalleorden | GET /detalleorden | DETALLE_ORDEN |
| delete-detalleorden-id | DELETE /detalleorden/{id} | DETALLE_ORDEN |

Las cinco rutas relativas de las interfaces `*ControllerDefinition`
(`POST /`, `PUT /{id}`, `GET /{id}`, `GET /`, `DELETE /{id}`) son contratos
de definición, no rutas públicas: se clasificaron en prioridad 3. No se
detectaron jobs ni SPs.

## Matriz CRUD

| Tabla | Proceso | C | R | U | D |
| --- | --- | --- | --- | --- | --- |
| CLIENTES | Cliente (save/update/findById/findAll/deleteById vía `ClienteServiceImpl`) | Sí | Sí | Sí | Sí |
| ORDENES | Orden (mismos cinco verbos vía `OrdenServiceImpl`) | Sí | Sí | Sí | Sí |
| PRODUCTOS | Producto (mismos cinco verbos vía `ProductoServiceImpl`) | Sí | Sí | Sí | Sí |
| DETALLE_ORDEN | Detalle de orden (mismos cinco verbos vía `DetalleOrdenServiceImpl`) | Sí | Sí | Sí | Sí |

Cada recurso expone los cinco verbos CRUD tanto en su implementación pública
como en la definición de contrato; no hay operaciones especiales ni
consultas JPA nativas (`@Query`, `EntityManager` ni `JdbcTemplate` no
aparecen en el código).

## SPs con reglas de negocio

| SP | Sugerencia | Flujos que dependen | Esfuerzo |
| --- | --- | --- | --- |
| — | — | — | — |

Ningún SP detectado: no existe `modernization/datasources.yaml`, no se corrió
`kit db extract` y el código no contiene SQL nativo ni llamadas a
procedimientos almacenados. La única regla de negocio visible en el modelo
es el cálculo del subtotal de `DetalleOrden` (campo `subtotal` no insertable
ni actualizable desde la entidad).

## Deuda priorizada

1. Imports rotos que impiden compilar — impacto alto, esfuerzo bajo: `DetalleOrden` importa `com.tano.sales.ordenes…Ordenes` y `com.tano.sales.productos…Productos` (inexistentes); `Orden` importa `com.tano.sales.orden.infrastructure.entity.Cliente` (inexistente); los adaptadores `ClienteSpiAdapter` y `ProductoSpiAdapter` importan `…infrastructure.projection.*` cuando la proyección vive en `…projection.*`.
2. Sin datasource ni driver JDBC — impacto alto, esfuerzo medio: `application.properties` solo define `spring.application.name=sales` y `pom.xml` no declara driver; el motor de base de datos no está confirmado y JPA no puede arrancar contra una base real.
3. Prueba en el árbol principal — impacto medio, esfuerzo bajo: `DetalleOrdenServiceTest` vive en `src/main/java/com/tano/sales/detalleorden/test/` en vez de `src/test`, por lo que Maven no la ejecuta como prueba y compila dependencias `test`-scope en el árbol principal.
4. Cobertura y CVEs sin medir — impacto medio, esfuerzo medio: JaCoCo y Dependency-Check no pudieron completarse (ver Inventario); hay que medirlos una vez que el proyecto compile.
5. Rutas duplicadas por definición — impacto bajo, esfuerzo bajo: las interfaces `*ControllerDefinition` declaran rutas relativas que duplican los cinco verbos de cada recurso; conviene consolidar el contrato en la implementación pública o documentar el prefijo de cada definición.

## C4 actual

```mermaid
flowchart TB
    Cliente[Cliente / API REST]
    Sales[sales<br/>Spring Boot 3.4.4 · Java 17]
    Clientes[ClienteControllerImplementation<br/>/clientes]
    Ordenes[OrdenControllerImplementation<br/>/ordenes]
    Productos[ProductoControllerImplementation<br/>/productos]
    Detalle[DetalleOrdenControllerImplementation<br/>/detalleorden]
    Servicios[*ServiceImpl<br/>puertos API/SPI]
    Adaptadores[*SpiAdapter<br/>+ repositorios JPA]
    BD[(Base de datos<br/>motor sin confirmar)]
    Cliente -->|REST CRUD| Clientes
    Cliente -->|REST CRUD| Ordenes
    Cliente -->|REST CRUD| Productos
    Cliente -->|REST CRUD| Detalle
    Clientes --> Servicios
    Ordenes --> Servicios
    Productos --> Servicios
    Detalle --> Servicios
    Servicios --> Adaptadores
    Adaptadores -->|JPA| BD
    Sales --- Clientes
    Sales --- Ordenes
    Sales --- Productos
    Sales --- Detalle
    Sales --- Servicios
    Sales --- Adaptadores
```
