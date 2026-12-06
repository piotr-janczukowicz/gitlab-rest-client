package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectDeploymentsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectDeploymentsListOrderBy> {

    GitLabProjectDeploymentsListOrderByTest() {
        super(
                GitLabProjectDeploymentsListOrderBy.class,
                GitLabProjectDeploymentsListOrderBy::of,
                GitLabProjectDeploymentsListOrderBy::value,
                "unknown-value");
    }
}
