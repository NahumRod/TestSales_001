# Análisis de Sales

Commit analizado `a545d725ab699922753ab5ed21d8b8a361290a60` · 2026-12-24 · Arquetipo A

## Resumen

Sales expone operaciones REST para clientes, productos, órdenes y sus líneas. Los servicios delegan en puertos SPI y los adaptadores usan repositorios JPA. La compilación falla antes de las pruebas, por lo que las rutas y los accesos descritos se deducen del código. Para Java 25 y Spring Boot 4.2, el kit estima 26,36 horas de trabajo humano y 4,95 horas de máquina, con un coste de IA de 38,32 USD, superior al tope configurado de 10 USD.

## Inventario

| Dato | Valor |
| --- | --- |
| Build / Java / framework | Maven, JAR, Java 17, Spring Boot 3.4.4 |
| Módulos y LOC | sales, 2369 líneas de código en src según cloc |
| Dependencias | 8 directas, 102 en el árbol Maven. SBOM CycloneDX en bom.json |
| Cobertura actual | Desconocida. JaCoCo no alcanzó la ejecución de pruebas |
| CVEs altas o críticas | Desconocidas. Dependency-Check agotó 45 s actualizando NVD |

## Flujos que ve el usuario (prioridad 1)

Cada colección admite POST y GET. Cada recurso individual admite GET, PUT y DELETE. El estimador cuenta también cinco contratos de interfaz sin prefijo, clasificados con prioridad 3.

| Flujo | Colección | Recurso individual | Tabla principal |
| --- | --- | --- | --- |
| Clientes | /clientes | /clientes/{id} | clientes |
| Catálogo | /productos | /productos/{id} | productos |
| Pedidos | /ordenes | /ordenes/{id} | ordenes |
| Líneas | /detalleorden | /detalleorden/{id} | detalle_orden |

## Matriz CRUD

| Tabla | Proceso | C | R | U | D |
| --- | --- | --- | --- | --- | --- |
| clientes | Gestión de clientes | POST | GET | PUT | DELETE |
| productos | Gestión del catálogo | POST | GET | PUT | DELETE |
| ordenes | Cabeceras de pedido | POST | GET | PUT | DELETE |
| detalle_orden | Líneas de pedido | POST | GET | PUT | DELETE |

## SPs con reglas de negocio

No se identificaron llamadas a procedimientos en el código. Sin instantánea del esquema ni fuentes declaradas al kit, queda pendiente confirmar si la base contiene reglas adicionales.

## Deuda priorizada

1. Reparar las importaciones de proyecciones en ClienteSpiAdapter y las referencias a Ordenes y Productos en DetalleOrden. Impacto alto, esfuerzo medio. Bloquean compilación y cobertura.
2. Verificar la configuración de persistencia y el controlador JDBC en el entorno de ejecución. El POM no declara un controlador y application.properties solo define el nombre. Impacto alto, esfuerzo medio.
3. Revisar DetalleOrdenServiceTest en src/main/java y confirmar su descubrimiento por la suite. Impacto medio, esfuerzo bajo.
4. Completar el análisis de vulnerabilidades con NVD actualizada. Impacto potencial alto, esfuerzo bajo.

## C4 actual

```mermaid
flowchart TB
  U[Consumidor de ventas] -->|HTTP JSON| C
  subgraph Sales [Sales · aplicación Spring Boot]
    C[Controladores REST] -->|Puertos API| S[Servicios de dominio]
    S -->|Puertos SPI| A[Adaptadores y mapeadores]
    A --> R[Repositorios Spring Data JPA]
  end
  R -->|JPA| B[(Base relacional prevista · motor sin confirmar)]
```
