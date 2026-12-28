# 2. Publicar `/v1` idéntico al golden master y diferir `/v2`

- Estado: propuesta
- Fecha: 2026-12-28
- Fase y paso: 3 / arquitectura objetivo; se ejecuta en la fase 5 (`publicar-v1`, `agregar-v2`)

## Contexto y problema

Los 25 flujos de `flows.yaml` son APIs públicas de prioridad 1 sobre rutas
sin prefijo (`/`, `/clientes`, `/ordenes`, `/productos`, `/detalleorden`).
El estándar exige todo endpoint bajo `/v{n}`: `/v1` conserva la respuesta del
legado tal cual y `/v2` usa el sobre estándar `data`/`meta` y errores
`application/problem+json` (RFC 9457), sin cambios incompatibles dentro de
una versión. El golden master de la fase 2 fija el comportamiento actual.

## Opciones consideradas

1. Migrar de golpe todos los endpoints a `/v2` con el sobre nuevo.
2. Publicar primero el contrato actual como `/v1` (mismas respuestas que el
   golden master) y agregar `/v2` como una versión nueva, con su mapeo.

## Decisión

Opción 2 porque una diferencia de formato en el paso único rompería a los
consumidores sin red de seguridad; con `/v1` congelado, `/v2` se puede
verificar contra el golden master transformado por el mapeo de campos y
coexistir mientras migran.

## Consecuencias

- Buenas: los consumidores actuales no cambian nada; cada versión se
  verifica por separado y `oasdiff` no encuentra cambios incompatibles
  dentro de `/v1`.
- Malas: dos versiones conviven y hay que mantener ambas hasta el retiro de
  `/v1` (con fecha, según `standard/api-contract.md`).
- Si cambia una salida del golden master: en `/v1`, ninguna. En `/v2`, solo
  el sobre `data`/`meta` y el formato de error, que es la diferencia
  intencional de la versión nueva y se acepta por este ADR.
