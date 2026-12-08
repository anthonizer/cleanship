package com.cleanship.rating;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;

@AnalyzeClasses(
    packages = "com.cleanship.rating",
    importOptions = ImportOption.DoNotIncludeTests.class)
final class ArchitectureTest {
  @ArchTest
  static final ArchRule core_should_only_depend_on_core_and_jdk =
      ArchRuleDefinition.classes()
          .that()
          .resideInAPackage("com.cleanship.rating.core..")
          .should()
          .onlyDependOnClassesThat()
          .resideInAnyPackage("com.cleanship.rating.core..", "java..");

  @ArchTest
  static final ArchRule domain_should_not_depend_on_outer_layers_or_frameworks =
      ArchRuleDefinition.noClasses()
          .that()
          .resideInAPackage("com.cleanship.rating.service.domain..")
          .should()
          .dependOnClassesThat()
          .resideInAnyPackage(
              "com.cleanship.rating.service.application..",
              "com.cleanship.rating.service.infrastructure..",
              "org.springframework..",
              "jakarta..");

  @ArchTest
  static final ArchRule application_should_not_depend_on_infrastructure_or_frameworks =
      ArchRuleDefinition.noClasses()
          .that()
          .resideInAPackage("com.cleanship.rating.service.application..")
          .should()
          .dependOnClassesThat()
          .resideInAnyPackage(
              "com.cleanship.rating.service.infrastructure..",
              "org.springframework..",
              "jakarta..");

  @ArchTest
  static final ArchRule application_contracts_should_not_depend_on_service_domain =
      ArchRuleDefinition.noClasses()
          .that()
          .resideInAnyPackage(
              "com.cleanship.rating.service.application.command..",
              "com.cleanship.rating.service.application.query..",
              "com.cleanship.rating.service.application.repository..")
          .and()
          .haveSimpleNameNotEndingWith("Handler")
          .should()
          .dependOnClassesThat()
          .resideInAPackage("com.cleanship.rating.service.domain..");

  @ArchTest
  static final ArchRule primary_adapters_should_not_depend_on_service_domain =
      ArchRuleDefinition.noClasses()
          .that()
          .resideInAnyPackage(
              "com.cleanship.rating.service.infrastructure.web..",
              "com.cleanship.rating.service.infrastructure.grpc..")
          .should()
          .dependOnClassesThat()
          .resideInAPackage("com.cleanship.rating.service.domain..")
          .allowEmptyShould(true);
}
