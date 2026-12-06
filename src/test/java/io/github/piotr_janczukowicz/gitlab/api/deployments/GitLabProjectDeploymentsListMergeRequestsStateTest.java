package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsState> {

    GitLabProjectDeploymentsListMergeRequestsStateTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsState.class,
                GitLabProjectDeploymentsListMergeRequestsState::of,
                GitLabProjectDeploymentsListMergeRequestsState::value,
                "unknown-value");
    }
}
