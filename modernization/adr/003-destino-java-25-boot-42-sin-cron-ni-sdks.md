# 3. Destino Java 25 y Spring Boot 4.2, sin instancia `cron` ni SDKs

- Estado: propuesta
- Fecha: 2026-12-28
- Fase y paso: 3 / plan; se ejecuta en la fase 4 (`boot-2.7-a-3.5`, `java-a-objetivo`, `boot-3.5-a-4`, `alinear-build`)

## Contexto y problema

`run.yaml` fija Java 25 y Spring Boot 4.2 (ambos permitidos por
`standard/versions.yaml`: Java 25 y línea 4.2, la vigente). El punto de
partida es Java 17 con Spring Boot 3.4.4 y Jackson 2. El detector reporta
`jobs: false` (sin `@Scheduled` ni jobs), sin stored procedures y
`sdks: []` en `run.yaml`. El estándar (COD-04) exige Jackson 3 con Spring
Boot 4.

## Opciones consideradas

1. Parar en la línea intermedia (Java 21 / Spring Boot 3.5) y quedarse con
   Jackson 2.
2. Subir por la ruta del catálogo hasta Java 25 y Spring Boot 4.2, con
   Jackson 3, y no crear instancia `cron` ni generar SDKs.

## Decisión

Opción 2 porque el destino está fijado en `run.yaml` y la ruta pasa por 3.5
de todas formas (`boot-2.7-a-3.5` → `java-a-objetivo` → `boot-3.5-a-4`), sin
quedar a mitad de camino. No se crea `cron` ni SDKs porque no hay jobs ni
consumidores con SDK pedido; crearlos sería código sin uso.

## Consecuencias

- Buenas: queda en la LTS de Java y en la línea de Spring Boot con soporte
  abierto, con Jackson 3 como exige el estándar.
- Malas: el salto a Boot 4 puede exigir ajustes de dependencias (p. ej.
  springdoc 2.1.0 y MapStruct 1.5.5.Final) que la fase 4 debe verificar
  contra build, pruebas y golden master; `alinear-build` los alinea.
- Si cambia una salida del golden master: ninguna; la subida de versiones es
  un cambio interno y cada paso del plan verifica el golden master.
