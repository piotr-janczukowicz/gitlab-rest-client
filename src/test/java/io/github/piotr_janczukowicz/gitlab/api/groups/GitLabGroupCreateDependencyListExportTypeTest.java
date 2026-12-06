package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupCreateDependencyListExportTypeTest
        extends AbstractClosedStringEnumTest<GitLabGroupCreateDependencyListExportType> {

    GitLabGroupCreateDependencyListExportTypeTest() {
        super(
                GitLabGroupCreateDependencyListExportType.class,
                GitLabGroupCreateDependencyListExportType::of,
                GitLabGroupCreateDependencyListExportType::value,
                "unknown-value");
    }
}
