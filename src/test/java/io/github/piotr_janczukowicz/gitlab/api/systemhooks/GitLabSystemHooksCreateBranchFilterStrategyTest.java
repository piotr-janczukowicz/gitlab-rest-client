package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSystemHooksCreateBranchFilterStrategyTest
        extends AbstractClosedStringEnumTest<GitLabSystemHooksCreateBranchFilterStrategy> {

    GitLabSystemHooksCreateBranchFilterStrategyTest() {
        super(
                GitLabSystemHooksCreateBranchFilterStrategy.class,
                GitLabSystemHooksCreateBranchFilterStrategy::of,
                GitLabSystemHooksCreateBranchFilterStrategy::value,
                "unknown-value");
    }
}
