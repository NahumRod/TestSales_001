// Reglas del estándar como pruebas. La fase 3 copia este archivo al repo modernizado
// (cambiando el paquete raíz) y congela las violaciones actuales con FreezingArchRule;
// la fase 5 las lleva a cero y quita el congelamiento.
// Requiere com.tngtech.archunit:archunit-junit5 en test.
package com.tano.sales;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.fields;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;
import static com.tngtech.archunit.library.freeze.FreezingArchRule.freeze;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.tano.sales", importOptions = ImportOption.DoNotIncludeTests.class)
class ArquitecturaEstandarTest {

  // Regla 2: sin ciclos entre módulos de dominio.
  @ArchTest
  static final ArchRule sinCiclos =
      freeze(slices().matching("com.tano.sales.(*)..").should().beFreeOfCycles());

  // Regla 3: domain sin frameworks ni adaptadores.
  @ArchTest
  static final ArchRule dominioPuro =
      freeze(
          noClasses()
              .that()
              .resideInAPackage("..domain..")
              .should()
              .dependOnClassesThat()
              .resideInAnyPackage(
                  "org.springframework..",
                  "jakarta.persistence..",
                  "tools.jackson..",
                  "com.fasterxml.jackson..",
                  "..adapters.."));

  // Regla 3: los adaptadores de entrada no usan los de salida.
  @ArchTest
  static final ArchRule entradaNoUsaSalida =
      freeze(
          noClasses()
              .that()
              .resideInAPackage("..adapters.in..")
              .should()
              .dependOnClassesThat()
              .resideInAPackage("..adapters.out.."));

  // Regla 6: sin javax.* de Java EE.
  @ArchTest
  static final ArchRule sinJavaxEe =
      freeze(
          noClasses()
              .should()
              .dependOnClassesThat()
              .resideInAnyPackage(
                  "javax.persistence..",
                  "javax.servlet..",
                  "javax.validation..",
                  "javax.ws.rs..",
                  "javax.ejb..",
                  "javax.inject..",
                  "javax.annotation.."));

  // Regla 6: inyección por constructor.
  @ArchTest
  static final ArchRule sinInyeccionPorCampo =
      freeze(
          fields()
              .should()
              .notBeAnnotatedWith("org.springframework.beans.factory.annotation.Autowired"));

  // Regla 6: DTOs como record (paquetes ..dto..).
  @ArchTest
  static final ArchRule dtosRecord =
      freeze(
          com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes()
              .that()
              .resideInAPackage("..dto..")
              .and()
              .areNotInterfaces()
              .should()
              .beRecords());
}
