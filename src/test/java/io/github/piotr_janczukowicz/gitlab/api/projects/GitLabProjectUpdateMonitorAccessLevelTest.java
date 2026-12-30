package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateMonitorAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateMonitorAccessLevel> {

    GitLabProjectUpdateMonitorAccessLevelTest() {
        super(
                GitLabProjectUpdateMonitorAccessLevel.class,
                GitLabProjectUpdateMonitorAccessLevel::of,
                GitLabProjectUpdateMonitorAccessLevel::value,
                "unknown-value");
    }
}
