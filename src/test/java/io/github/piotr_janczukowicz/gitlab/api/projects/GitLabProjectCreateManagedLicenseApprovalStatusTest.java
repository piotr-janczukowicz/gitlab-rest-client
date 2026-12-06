package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateManagedLicenseApprovalStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateManagedLicenseApprovalStatus> {

    GitLabProjectCreateManagedLicenseApprovalStatusTest() {
        super(
                GitLabProjectCreateManagedLicenseApprovalStatus.class,
                GitLabProjectCreateManagedLicenseApprovalStatus::of,
                GitLabProjectCreateManagedLicenseApprovalStatus::value,
                "unknown-value");
    }
}
