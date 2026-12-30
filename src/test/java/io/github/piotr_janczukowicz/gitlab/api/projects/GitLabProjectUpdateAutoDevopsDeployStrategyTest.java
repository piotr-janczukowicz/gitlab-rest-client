package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateAutoDevopsDeployStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateAutoDevopsDeployStrategy> {

    GitLabProjectUpdateAutoDevopsDeployStrategyTest() {
        super(
                GitLabProjectUpdateAutoDevopsDeployStrategy.class,
                GitLabProjectUpdateAutoDevopsDeployStrategy::of,
                GitLabProjectUpdateAutoDevopsDeployStrategy::value,
                "unknown-value");
    }
}
