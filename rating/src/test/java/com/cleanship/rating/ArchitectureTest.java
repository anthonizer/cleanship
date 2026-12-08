package com.cleanship.rating;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;

@AnalyzeClasses(
    packages = "com.cleanship.rating",
    importOptions = ImportOption.DoNotIncludeTests.class)
final class ArchitectureTest {}
