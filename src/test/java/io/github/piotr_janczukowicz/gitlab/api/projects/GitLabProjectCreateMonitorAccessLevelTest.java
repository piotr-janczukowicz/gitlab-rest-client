package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateMonitorAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateMonitorAccessLevel> {

    GitLabProjectCreateMonitorAccessLevelTest() {
        super(
                GitLabProjectCreateMonitorAccessLevel.class,
                GitLabProjectCreateMonitorAccessLevel::of,
                GitLabProjectCreateMonitorAccessLevel::value,
                "unknown-value");
    }
}
