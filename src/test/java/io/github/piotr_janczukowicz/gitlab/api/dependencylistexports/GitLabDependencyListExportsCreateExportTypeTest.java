package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDependencyListExportsCreateExportTypeTest
        extends AbstractClosedStringEnumTest<GitLabDependencyListExportsCreateExportType> {

    GitLabDependencyListExportsCreateExportTypeTest() {
        super(
                GitLabDependencyListExportsCreateExportType.class,
                GitLabDependencyListExportsCreateExportType::of,
                GitLabDependencyListExportsCreateExportType::value,
                "unknown-value");
    }
}
