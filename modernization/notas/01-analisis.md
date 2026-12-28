# Fase 1 — Análisis: correcciones manuales

Fecha: 2026-12-28 · Commit analizado: `b52a1cf` · Rama: `modernize/2026-12-28-2`

Se ejecutó `kit extract .` sin re-ejecutarlo después de las correcciones manuales,
para no perder los elementos añadidos a mano (el extract conserva resúmenes y
prioridades, pero regenera la lista de elementos).

## 1. Setters de identidad de las entidades no indexados

**Problema:** el extractor no indexa los métodos que siguen a una `@Entity` en el
mismo archivo, pero sí registra relaciones `llama` hacia sus setters desde los
adapters (MapStruct). Quedaban 4 relaciones colgantes.

**Corrección:** se añadieron manualmente a `modernization/knowledge/elementos.jsonl`
los 4 métodos `metodo` públicos, con `commit: b52a1cf`:

- `repo:com.tano.sales.cliente.infrastructure.entity.Cliente#setClienteId(Long)` — `Cliente.java:109`
- `repo:com.tano.sales.orden.infrastructure.entity.Orden#setOrdenId(Long)` — `Orden.java:86`
- `repo:com.tano.sales.producto.infrastructure.entity.Producto#setProductoId(Long)` — `Producto.java:84`
- `repo:com.tano.sales.detalleorden.infrastructure.entity.DetalleOrden#setDetalleId(Long)` — `DetalleOrden.java:62`

## 2. Tablas de los flujos vacías

**Problema:** el extractor dejó `tablas: []` en los 25 flujos. Su búsqueda parte
de los IDs de endpoint (`repo:POST /clientes`), mientras que las relaciones
`lee`/`escribe` tienen origen en IDs de método, por lo que no alcanzaba ninguna tabla.

**Corrección:** se completaron las `tablas` de `modernization/flows.yaml` según la
ruta: raíz y `clientes` → `bd:CLIENTES`, `ordenes` → `bd:ORDENES`, `productos` →
`bd:PRODUCTOS`, `detalleorden` → `bd:DETALLE_ORDEN`. Todas las prioridades quedaron
en 1 (APIs públicas), `sps: []` y `casos_de_uso: []` en todos.

## 3. `kit learn add` no aplicable a esta fase

Se intentó registrar las correcciones anteriores con
`/opt/kit/scripts/kit learn add`, pero `Learn.java` exige un paso del catálogo
(`/opt/kit/catalog/steps/`, fases 4 y 5) y la fase 1 no define ninguno; además
`check-phase . 1` no exige `notas/` ni `aprendizajes.yaml`. Por eso las
correcciones quedan documentadas solo en esta nota y se aclara en el mensaje final.

## Sin SPs / jobs

No hay `datasources.yaml`, por lo que no se corrió `kit db extract` (lo corre el
orquestador; el agente nunca se conecta a una base). En el código tampoco hay
`@Scheduled`, `StoredProcedure`, `CallableStatement` ni `nativeQuery`, y los
repositorios son `JpaRepository` sin queries nativas.
