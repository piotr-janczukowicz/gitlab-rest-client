package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserAutoDevopsDeployStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserAutoDevopsDeployStrategy> {

    GitLabProjectCreateUserAutoDevopsDeployStrategyTest() {
        super(
                GitLabProjectCreateUserAutoDevopsDeployStrategy.class,
                GitLabProjectCreateUserAutoDevopsDeployStrategy::of,
                GitLabProjectCreateUserAutoDevopsDeployStrategy::value,
                "unknown-value");
    }
}
