# 4. Publicar el contrato actual como `/v1` y declarar la autenticacion sin aplicarla

- Estado: aceptado
- Fecha: 2026-12-28
- Fase y paso: 5 / publicar-v1

## Contexto y problema

Los controladores exponian las rutas sin prefijo (`/clientes`, `/ordenes`,
`/productos`, `/detalleorden` y la raiz `/`, que devolvia 404 de
recurso estatico). El estandar exige todo endpoint bajo `/v{n}` y el
contrato code-first generado con springdoc como artefacto en cada build.

## Decision

- Prefijar con `/v1` las cuatro rutas de dominio; no se conserva alias sin
  prefijo, porque no hay consumidores que lo impidan en este repo y el
  golden master se verifica con `prefijo: "/v1"` (la captura es la del
  legado sin prefijo).
- Generar `target/openapi/v1.json` con `springdoc-openapi-maven-plugin` 1.6
  en `process-classes`.
- Declarar en `securitySchemes` el esquema `bearerAuth` (HTTP bearer/JWT).
  El codigo actual no tiene ninguna dependencia ni filtro de seguridad: no
  se aplica autenticacion; el esquema queda declarado para consumidores y
  SDKs sin cambiar el comportamiento verificado.
- Los cinco casos de la raiz (404 de recurso estatico) cambian solo en
  `cuerpo.path` y `cuerpo.message`, que ahora nombran la ruta `/v1/...`;
  se aceptan esos dos campos por caso en `diferencias_aceptadas` de
  `casos.yaml` con este ADR. El resto de los 33 casos queda identico.

## Consecuencias

- `/v1` es el contrato congelado para la fase 5; `/v2` se agrega despues.
- Si se aplica autenticacion real, se activa el esquema ya declarado sin
  cambiar las rutas.
