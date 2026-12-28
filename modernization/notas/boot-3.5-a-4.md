# boot-3.5-a-4 (Spring Boot 3.5.16 → 4.2.1)

La receta `UpgradeSpringBoot_4_0` más `UpgradeParentVersion` a `4.2.x` subió
el parent a `4.2.1`, cambió `spring-boot-starter-web` por
`spring-boot-starter-webmvc` y puso `springdoc` en `3.0.3`. Build, pruebas y
golden master pasaron, pero `sin-cves-nuevas` falló: springdoc 3.0.3 trae
`swagger-ui 5.32.2` (DOMPurify 3.3.2) con `CVE-2026-116803` (CVSS 10.0).

## CVE >= 7 en swagger-ui (DOMPurify)

Corrección manual: subir `springdoc.version` de `3.0.3` a `3.3.1` (última
3.x), que trae `swagger-ui 5.36.0` con DOMPurify 3.4.17. Queda solo
`CVE-2026-140391` (unscored, medium, por debajo del umbral
`failBuildOnCVSS=7`); `CVE-2026-144292` sigue suprimida con la justificación
registrada en el paso `boot-2.7-a-3.5`. No se omitió la verificación ni se
añadieron supresiones nuevas.
