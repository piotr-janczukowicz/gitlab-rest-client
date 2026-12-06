package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRunnerControllersUpdateStateTest extends AbstractClosedStringEnumTest<GitLabRunnerControllersUpdateState> {

    GitLabRunnerControllersUpdateStateTest() {
        super(
                GitLabRunnerControllersUpdateState.class,
                GitLabRunnerControllersUpdateState::of,
                GitLabRunnerControllersUpdateState::value,
                "unknown-value");
    }
}
