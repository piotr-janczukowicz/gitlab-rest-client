package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateBuildGitStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateBuildGitStrategy> {

    GitLabProjectCreateBuildGitStrategyTest() {
        super(
                GitLabProjectCreateBuildGitStrategy.class,
                GitLabProjectCreateBuildGitStrategy::of,
                GitLabProjectCreateBuildGitStrategy::value,
                "unknown-value");
    }
}
