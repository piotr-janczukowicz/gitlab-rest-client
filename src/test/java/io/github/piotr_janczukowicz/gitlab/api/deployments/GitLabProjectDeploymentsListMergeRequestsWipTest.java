package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsWipTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsWip> {

    GitLabProjectDeploymentsListMergeRequestsWipTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsWip.class,
                GitLabProjectDeploymentsListMergeRequestsWip::of,
                GitLabProjectDeploymentsListMergeRequestsWip::value,
                "unknown-value");
    }
}
