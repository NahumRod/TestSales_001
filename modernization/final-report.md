# Reporte final: sales

- Repo: `https://github.com/NahumRod/TestSales_001` (`com.tano:sales`)
- Rama de modernización: `modernize/2026-12-28-2`; rama principal: `master`
- Destino (`modernization/run.yaml`): Java 25, Spring Boot 4.2, SDKs `[]`
- Kit: 0.2.0
- Fecha de la verificación de la fase 6: 2026-12-28
- Último commit de código antes de esta entrega: `5333dab` (fase 5)

## Antes y después

| Dato | Antes | Después |
| --- | --- | --- |
| Java | 17 (`detected.yaml` de la fase 0) | 25 (`pom.xml`: `<java.version>25</java.version>`) |
| Spring Boot | 3.4.4 | 4.2.1 (parent; línea 4.2 pedida) |
| Jackson | 2 (implícito con Spring Boot 3.4) | 3 (`tools.jackson.*`; detector reporta `jackson: "3"`) |
| CVEs altas o críticas | No escaneadas en la fase 1: no se corrió OWASP Dependency-Check ni CycloneDX | Sin CVEs nuevas con CVSS >= 7 en las verificaciones `sin-cves-nuevas` de `boot-2.7-a-3.5` y `boot-3.5-a-4`; `dependency-check` configurado con `failBuildOnCVSS=7` y `autoUpdate=false` (base local del 2026-12-28). Una supresión única y justificada: `CVE-2026-144292` (DOMPurify 3.4.17 vía swagger-ui 5.36.0, sin parche en ninguna release de swagger-ui). `SEC-01` se verifica en el pipeline |
| Cobertura | No medida: JaCoCo no se había corrido en la fase 1 | Medida con `./mvnw -B verify` el 2026-12-28 (78 clases): línea 67,2 % (631/939), instrucción 68,1 % (2430/3569), método 61,7 % (254/412), rama 31,6 % (12/38). `TST-02` es regla `[herramienta]`: la cobertura de código nuevo la evalúa el quality gate `Modernizacion` (JaCoCo + SonarQube) en el pipeline, no un umbral local en JaCoCo |
| Violaciones de arquitectura | 4 congeladas (`dominioPuro`: los 4 `*ServiceImpl` anotados con `@Service`); el resto de reglas de `ArquitecturaEstandarTest`, 0 | 0 congeladas: ya no hay reglas `FreezingArchRule` en el código y `ArquitecturaEstandarTest` (6 pruebas) y `ModulosNegocioSinBaseTest` (1) pasan en el `verify` de la fase 6 |
| Pruebas | 21 en la suite base (`baseline-tests.json`, commit `b8095e3`, 10 aserciones, 0 deshabilitadas) | 43 pruebas, 0 fallos, 0 errores, 0 omitidas, en `./mvnw -B verify` el 2026-12-28 (incluye JaCoCo, CycloneDX y `spotless:check`) |
| Contratos / golden master | 25 flujos de prioridad 1, sin prefijo de versión | `/v1` idéntico al golden master (38 casos, con prefijo `/v1` y las 5 diferencias de raíz aceptadas por ADR 004) y `/v2` con sobre `data`/`meta` y errores RFC 9457; OpenAPI generado con springdoc |
| SDKs | — | Ninguno: `sdks: []` en `run.yaml`, por lo que no se publicó ningún SDK (ADR 003) |

## Cumplimiento del estándar

Salida de `kit check-standard .` el 2026-12-28 (devuelve 0):

```text
Estándar v1 · tipo de repo: negocio · Java 25 · Spring Boot 4.2
  [cumple]      PLT-01 Java en la versión LTS pedida
  [cumple]      PLT-02 Spring Boot en la línea pedida
  [cumple]      BLD-01 Maven o Gradle con wrapper (Ant se migra a Maven)
  [cumple]      PLT-03 APIs empresariales jakarta.*, sin javax.* de Java EE
  [cumple]      TST-01 JUnit Jupiter, sin JUnit 3 o 4
  [herramienta] TST-02 Cobertura en código nuevo según el quality gate → JaCoCo + SonarQube (quality gate Modernizacion)
  [cumple]      OBS-01 SLF4J + Logback; sin Log4j 1.x
  [cumple]      OBS-02 Sin System.out ni System.err en código de producción
  [cumple]      OBS-03 Actuator, Micrometer y OpenTelemetry con traceparent propagado
  [cumple]      COD-01 Inyección por constructor, sin @Autowired en campos
  [herramienta] COD-02 DTOs como record → ArchUnit (standard/archunit)
  [herramienta] COD-03 Formato automático → spotless:check
  [cumple]      COD-04 Jackson 3 con Spring Boot 4 (Jackson 2 con 3.5)
  [herramienta] ARQ-01 Hexagonal y módulos por dominio; domain sin Spring, JPA ni Jackson → ArchUnit (standard/archunit)
  [herramienta] ARQ-02 Sin ciclos entre módulos; solo se usa la API pública de otro módulo → ArchUnit o Spring Modulith
  [herramienta] ARQ-03 La instancia api no tiene datasource ni JDBC/JPA → ArchUnit (standard/archunit)
  [cumple]      API-01 Todo endpoint bajo /v{n}; OpenAPI 3.1 generado con springdoc
  [herramienta] API-02 /v2 con sobre data/meta y errores RFC 9457 → Pruebas de contrato v2 contra golden master
  [herramienta] API-03 Sin cambios incompatibles dentro de una versión → oasdiff breaking
  [cumple]      SEC-01 Sin CVEs altas o críticas → OWASP Dependency-Check (failBuildOnCVSS=7)
  [cumple]      SEC-02 SBOM CycloneDX en cada build
  [herramienta] SEC-03 Sin secretos en el repositorio → gitleaks detect
Resultado: CUMPLE (las reglas [herramienta] las verifica el pipeline)
```

Las reglas `[herramienta]` no las evalúa `kit check-standard` sobre el código: las
verifica el pipeline y las herramientas asociadas (JaCoCo/SonarQube, ArchUnit,
`spotless:check`, pruebas de contrato v2, oasdiff, OWASP Dependency-Check y
gitleaks). El `verify` local de la fase 6 ejercita ArchUnit, `spotless:check`
y JaCoCo; el resto queda para el pipeline de entrega.

## Pasos ejecutados

De `modernization/state.yaml` (10 pasos, fases 4 y 5), con el commit que los
completa y las ediciones manuales documentadas en `modernization/notas/<paso>.md`
y registradas en `modernization/aprendizajes.yaml`:

| Paso | Commit | Verificaciones | Ediciones manuales |
| --- | --- | --- | --- |
| `reparar-build` | `ed0c6fd` | build, pruebas | Sí: `notas/reparar-build.md` |
| `boot-2.7-a-3.5` | `0b19397` | build, pruebas, golden-master, sin-cves-nuevas | Sí: `notas/boot-2.7-a-3.5.md` |
| `java-a-objetivo` | `3e4e07e` | build, pruebas, golden-master | No |
| `boot-3.5-a-4` | `dd4ce2b` | build, pruebas, golden-master, sin-cves-nuevas | Sí: `notas/boot-3.5-a-4.md` |
| `alinear-build` | `94c74ed`, `b391439`, `4eb5920` | build, pruebas, golden-master | Sí: `notas/alinear-build.md` |
| `publicar-v1` | `d4416dd` | build, pruebas, golden-master | No (nota en ADR 004) |
| `extraer-capa-datos` | `181a890` | build, pruebas, pruebas-capa-datos | No |
| `api-a-sdk-datos` | `7497e16` | build, pruebas, golden-master, archunit | No |
| `modularizar` | `fbf969e` | build, pruebas, golden-master, archunit | No |
| `agregar-v2` | `d2b16f0` | build, pruebas, golden-master | Sí: `notas/agregar-v2.md` |

La aprobación del plan quedó registrada en `state.yaml` (`aprobaciones.plan`)
como aprobación del agente en ejecución directa, pendiente de confirmación
humana; no se abre el PR de este repo en la fase 6 (lo abre `fase.sh` al pasar
la fase) y la revisión humana ocurre en GitHub.

## ADRs

- `modernization/adr/001-particion-tres-capas.md` — Partir en tres capas y dejar la instancia `api` sin base de datos.
- `modernization/adr/002-v1-identico-y-v2-diferido.md` — Publicar `/v1` idéntico al golden master y diferir `/v2`.
- `modernization/adr/003-destino-java-25-boot-42-sin-cron-ni-sdks.md` — Destino Java 25 y Spring Boot 4.2, sin instancia `cron` ni SDKs.
- `modernization/adr/004-publicar-v1.md` — Publicar el contrato actual como `/v1` y declarar la autenticación sin aplicarla.

## Pipeline

Copiado de `templates/pipeline/github-actions.yml` a
`.github/workflows/modernizacion.yml` (el repo es de GitHub; no había
pipeline previo). Único cambio respecto de la plantilla: `branches: [main]`
→ `branches: [master]`, porque la rama principal es `master`
(`rama_base` en `run.yaml`). En cada PR y en cada merge a `master` corre
`kit check-standard .` y `kit extract .`, sin IA.

## SDKs

Ninguno: `sdks: []` en `modernization/run.yaml`. No hay paso
`generar-sdks` en el plan y no se publicó ningún SDK.

## Pull requests

| Repo | PR | Aprueba |
| --- | --- | --- |
| `NahumRod/TestSales_001` | No abierto por el agente: al pasar la fase, `fase.sh` abre uno en borrador contra `master` | Revisión humana en GitHub |
