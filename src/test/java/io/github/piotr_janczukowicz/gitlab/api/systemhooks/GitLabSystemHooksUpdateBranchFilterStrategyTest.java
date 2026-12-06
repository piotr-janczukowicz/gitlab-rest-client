package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSystemHooksUpdateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabSystemHooksUpdateBranchFilterStrategy> {

    GitLabSystemHooksUpdateBranchFilterStrategyTest() {
        super(
                GitLabSystemHooksUpdateBranchFilterStrategy.class,
                GitLabSystemHooksUpdateBranchFilterStrategy::of,
                GitLabSystemHooksUpdateBranchFilterStrategy::value,
                "unknown-value");
    }
}
