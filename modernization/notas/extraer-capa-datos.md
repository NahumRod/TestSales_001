# Extracción de la capa de datos / completado del conocimiento (fase 1)

Edición manual tras `kit extract .`: el extractor no genera los setters de
identificador de las entidades JPA (salta los métodos de clases `@Entity`),
por lo que cuatro relaciones `invoca` de los adaptadores `*SpiAdapter#update`
apuntaban a elementos inexistentes. Se añadieron manualmente los métodos
`setClienteId`, `setOrdenId`, `setProductoId` y `setDetalleId` con su
ubicación, firma y visibilidad reales, y se completaron con
`origen_resumen: ia` los resúmenes de los 25 endpoints, las 4 entidades y los
20 métodos públicos de los `*ServiceImpl`. Además se ajustaron las
prioridades de `flows.yaml`: las 5 rutas relativas de las interfaces
`*ControllerDefinition` pasan a prioridad 3 y las 20 implementaciones
públicas a prioridad 1, cada una con su tabla (`CLIENTES`, `ORDENES`,
`PRODUCTOS` o `DETALLE_ORDEN`). No se volvió a correr `kit extract` después
de esta edición, porque reescribiría los elementos y borraría los setters
añadidos a mano (los resúmenes y prioridades sí se conservan).
