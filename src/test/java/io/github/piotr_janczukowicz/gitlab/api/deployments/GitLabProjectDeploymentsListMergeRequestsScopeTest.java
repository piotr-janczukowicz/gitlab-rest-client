package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsScopeTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsScope> {

    GitLabProjectDeploymentsListMergeRequestsScopeTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsScope.class,
                GitLabProjectDeploymentsListMergeRequestsScope::of,
                GitLabProjectDeploymentsListMergeRequestsScope::value,
                "unknown-value");
    }
}
