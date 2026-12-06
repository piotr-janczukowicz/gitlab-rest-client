package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsApprovalStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsApprovalStatus> {

    GitLabProjectDeploymentsApprovalStatusTest() {
        super(
                GitLabProjectDeploymentsApprovalStatus.class,
                GitLabProjectDeploymentsApprovalStatus::of,
                GitLabProjectDeploymentsApprovalStatus::value,
                "unknown-value");
    }
}
