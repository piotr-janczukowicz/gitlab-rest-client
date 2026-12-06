package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateDependencyListExportTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateDependencyListExportType> {

    GitLabProjectCreateDependencyListExportTypeTest() {
        super(
                GitLabProjectCreateDependencyListExportType.class,
                GitLabProjectCreateDependencyListExportType::of,
                GitLabProjectCreateDependencyListExportType::value,
                "unknown-value");
    }
}
