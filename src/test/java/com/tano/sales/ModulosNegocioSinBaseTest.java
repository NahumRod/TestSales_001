package com.tano.sales;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

// Los módulos de negocio no dependen de JPA/JDBC: la persistencia vive solo
// en com.tano.sales.datos y se accede vía su SDK. Variante acotada de
// InstanciaApiSinBaseTest, ya que JPA sigue en el mismo arranque.
@AnalyzeClasses(
    packages = {
      "com.tano.sales.cliente",
      "com.tano.sales.orden",
      "com.tano.sales.producto",
      "com.tano.sales.detalleorden"
    },
    importOptions = ImportOption.DoNotIncludeTests.class)
class ModulosNegocioSinBaseTest {

  @ArchTest
  static final ArchRule sinBase =
      noClasses()
          .should()
          .dependOnClassesThat()
          .resideInAnyPackage(
              "java.sql..",
              "javax.sql..",
              "jakarta.persistence..",
              "org.springframework.jdbc..",
              "org.springframework.data.jpa..",
              "org.hibernate..");
}
