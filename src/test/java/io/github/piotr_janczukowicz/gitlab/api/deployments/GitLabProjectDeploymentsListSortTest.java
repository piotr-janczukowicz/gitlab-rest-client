package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListSortTest extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListSort> {

    GitLabProjectDeploymentsListSortTest() {
        super(
                GitLabProjectDeploymentsListSort.class,
                GitLabProjectDeploymentsListSort::of,
                GitLabProjectDeploymentsListSort::value,
                "unknown-value");
    }
}
