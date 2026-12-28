# alinear-build (alineación con el estándar)

Paso mixto, guiado por `process/guias/alinear-build.md`: no hay receta de
OpenRewrite; los cambios son de build y de formato.

## Build (`pom.xml`, commit propio)

- Dependencias de observabilidad (versiones gestionadas por el parent de
  Boot 4.2.1, sin `<version>`): `spring-boot-starter-actuator`,
  `io.micrometer:micrometer-tracing-bridge-otel` (1.8.1) y
  `io.opentelemetry:opentelemetry-exporter-otlp` (1.68.0).
- JaCoCo `org.jacoco:jacoco-maven-plugin:0.8.16`: `prepare-agent` y `report`
  en `verify`.
- CycloneDX `org.cyclonedx:cyclonedx-maven-plugin:2.9.3`: `makeBom` en
  `verify` (genera `target/bom.xml`).
- Spotless `com.diffplug.spotless:spotless-maven-plugin:3.12.0`:
  `check` en `verify`, `googleJavaFormat` con estilo `GOOGLE`.
- OWASP Dependency-Check ya estaba declarado en pasos anteriores
  (`failBuildOnCVSS=7`, supresión justificada de `CVE-2026-144292` y
  `autoUpdate=false` por el límite de peticiones de NVD); no se tocó.

Código: `src/main` ya no tenía `@Autowired` en campos ni `System.out` /
`System.err` (solo los tests usan `@Autowired`), así que no hizo falta
cambiar código de producción ni de pruebas más allá del formato.

## Corrección manual: JaCoCo sin datos de ejecución

Con el `pom.xml` inicial, `./mvnw -B verify` pasaba pero JaCoCo avisaba:

    Skipping JaCoCo execution due to missing execution data file.

El `argLine` fijo de `maven-surefire-plugin` (`-javaagent:...mockito...`,
añadido en `java-a-objetivo`) pisaba la propiedad `argLine` que inyecta
`jacoco:prepare-agent`, de modo que el agente de JaCoCo nunca se cargaba.
Corrección: `<argLine>${argLine} -javaagent:${org.mockito:mockito-core:jar}</argLine>`
en Surefire. Verificado: se genera `target/jacoco.exec` y
`target/site/jacoco/index.html`, y las 27 pruebas siguen en verde (incluida
la de Mockito).

## Corrección manual: formato con Spotless

El primer `verify` falló en `spotless:check`: 79 archivos con violaciones
(formato mixto de tabulaciones y espacios). Corrección, en un commit
separado y solo de formato, según la guía:

    ./mvnw spotless:apply

Sin cambios semánticos: tras aplicar, `verify` completo pasa (27 pruebas,
JaCoCo, CycloneDX y `spotless:check`).
