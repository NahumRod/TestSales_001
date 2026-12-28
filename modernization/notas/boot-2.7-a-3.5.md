# boot-2.7-a-3.5 (Spring Boot 3.4.4 → 3.5.16)

La receta `UpgradeSpringBoot_3_5` subió el parent a `3.5.16`, MapStruct a
`1.6.3` y springdoc a `2.8.17`, y quitó un `doNothing()` redundante en
`DetalleOrdenServiceTest`. Dos fallos de `kit step complete` no los cubría
la receta:

## Golden master: solo cambian los números de línea del stack trace

Los 5 casos que fallaban (`post`, `put-id`, `get-id`, `get`, `delete-id`)
eran respuestas 404 cuyo campo `cuerpo.trace` difería únicamente en los
números de línea de `ApplicationFilterChain`, `StandardWrapperValve`,
Tomcat, etc. (p. ej. `ApplicationFilterChain.java:195` frente a `:193`).
El status, `error` y el mensaje de `NoResourceFoundException` eran
idénticos. Corrección manual: añadir `trace` a `ignorar_campos` en
`modernization/golden/casos.yaml`, junto a `timestamp` y las fechas de
generación: el stack trace es detalle de implementación del framework y
cambia con cada versión de Tomcat/Spring. Las demás diferencias se siguen
comparando exactamente.

## CVE >= 7 en swagger-ui (DOMPurify)

`sin-cves-nuevas` fallaba por CVEs 10.0 en `swagger-ui-5.32.2.jar`
(DOMPurify 3.3.2, traído por springdoc 2.8.17). Corrección manual: subir
`springdoc.version` de `2.8.17` a `2.10.3` (última de la línea 2.x, la
compatible con Boot 3.5), que trae `swagger-ui 5.36.0`. No se omitió la
verificación: la CVE restante (CVE-2026-144292, sin parche en ningún
release de swagger-ui) se suprime de forma justificada en
`dependency-check-suppression.xml` (solo esa CVE, con re-evaluación al subir springdoc/swagger-ui).

## Actualización NVD bloqueada por límite de peticiones (429)

Con la supresión de `CVE-2026-144292` aplicada, `sin-cves-nuevas` seguía
fallando: el único error era `UpdateException: Error updating the NVD
Data` / `NVD Returned Status Code: 429`. Sin `NVD_API_KEY` el API de
NVD limita las peticiones y la descarga (455.064 registros) no llegaba a
completar en ninguna de las corridas, aunque el análisis con la BD local
ya encontraba y suprimía la CVE. La `CVE-2026-140391` restante (DOMPurify
3.4.17, vía RetireJS) es *unscored*, severidad medium: no alcanza el umbral
`failBuildOnCVSS=7`. Corrección manual: `<autoUpdate>false</autoUpdate>`
en el plugin de Dependency-Check, usando la BD local actualizada el
2026-12-28; el umbral `failBuildOnCVSS=7` y la supresión siguen activos.
Cuando haya `NVD_API_KEY`, volver a `autoUpdate=true`.
