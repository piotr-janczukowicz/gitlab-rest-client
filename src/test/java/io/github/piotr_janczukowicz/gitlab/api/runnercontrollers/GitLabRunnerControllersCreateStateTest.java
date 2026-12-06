package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRunnerControllersCreateStateTest extends AbstractClosedStringEnumTest<GitLabRunnerControllersCreateState> {

    GitLabRunnerControllersCreateStateTest() {
        super(
                GitLabRunnerControllersCreateState.class,
                GitLabRunnerControllersCreateState::of,
                GitLabRunnerControllersCreateState::value,
                "unknown-value");
    }
}
