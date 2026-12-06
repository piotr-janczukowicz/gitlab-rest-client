package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateManagedLicenseApprovalStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateManagedLicenseApprovalStatus> {

    GitLabProjectUpdateManagedLicenseApprovalStatusTest() {
        super(
                GitLabProjectUpdateManagedLicenseApprovalStatus.class,
                GitLabProjectUpdateManagedLicenseApprovalStatus::of,
                GitLabProjectUpdateManagedLicenseApprovalStatus::value,
                "unknown-value");
    }
}
