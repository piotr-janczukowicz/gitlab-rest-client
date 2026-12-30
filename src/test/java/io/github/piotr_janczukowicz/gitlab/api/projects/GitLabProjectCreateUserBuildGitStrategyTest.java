package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserBuildGitStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserBuildGitStrategy> {

    GitLabProjectCreateUserBuildGitStrategyTest() {
        super(
                GitLabProjectCreateUserBuildGitStrategy.class,
                GitLabProjectCreateUserBuildGitStrategy::of,
                GitLabProjectCreateUserBuildGitStrategy::value,
                "unknown-value");
    }
}
