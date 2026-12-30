package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAutoDevopsDeployStrategyTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAutoDevopsDeployStrategy> {

    GitLabProjectCreateAutoDevopsDeployStrategyTest() {
        super(
                GitLabProjectCreateAutoDevopsDeployStrategy.class,
                GitLabProjectCreateAutoDevopsDeployStrategy::of,
                GitLabProjectCreateAutoDevopsDeployStrategy::value,
                "unknown-value");
    }
}
