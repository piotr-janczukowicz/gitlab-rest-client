package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserMonitorAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserMonitorAccessLevel> {

    GitLabProjectCreateUserMonitorAccessLevelTest() {
        super(
                GitLabProjectCreateUserMonitorAccessLevel.class,
                GitLabProjectCreateUserMonitorAccessLevel::of,
                GitLabProjectCreateUserMonitorAccessLevel::value,
                "unknown-value");
    }
}
