package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsOrderBy> {

    GitLabProjectDeploymentsListMergeRequestsOrderByTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsOrderBy.class,
                GitLabProjectDeploymentsListMergeRequestsOrderBy::of,
                GitLabProjectDeploymentsListMergeRequestsOrderBy::value,
                "unknown-value");
    }
}
