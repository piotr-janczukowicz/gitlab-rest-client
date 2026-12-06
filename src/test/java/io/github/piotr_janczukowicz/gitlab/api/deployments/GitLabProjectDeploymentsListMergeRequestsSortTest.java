package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListMergeRequestsSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListMergeRequestsSort> {

    GitLabProjectDeploymentsListMergeRequestsSortTest() {
        super(
                GitLabProjectDeploymentsListMergeRequestsSort.class,
                GitLabProjectDeploymentsListMergeRequestsSort::of,
                GitLabProjectDeploymentsListMergeRequestsSort::value,
                "unknown-value");
    }
}
