package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectEnvironmentsListStatesTest
        extends AbstractClosedStringEnumTest<GitLabProjectEnvironmentsListStates> {

    GitLabProjectEnvironmentsListStatesTest() {
        super(
                GitLabProjectEnvironmentsListStates.class,
                GitLabProjectEnvironmentsListStates::of,
                GitLabProjectEnvironmentsListStates::value,
                "unknown-value");
    }
}
