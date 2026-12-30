package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateBuildGitStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateBuildGitStrategy> {

    GitLabProjectUpdateBuildGitStrategyTest() {
        super(
                GitLabProjectUpdateBuildGitStrategy.class,
                GitLabProjectUpdateBuildGitStrategy::of,
                GitLabProjectUpdateBuildGitStrategy::value,
                "unknown-value");
    }
}
