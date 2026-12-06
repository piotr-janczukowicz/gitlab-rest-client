package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectStatusComplianceExternalControlStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectStatusComplianceExternalControlStatus> {

    GitLabProjectStatusComplianceExternalControlStatusTest() {
        super(
                GitLabProjectStatusComplianceExternalControlStatus.class,
                GitLabProjectStatusComplianceExternalControlStatus::of,
                GitLabProjectStatusComplianceExternalControlStatus::value,
                "unknown-value");
    }
}
