package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateAnalyticsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateAnalyticsAccessLevel> {

    GitLabProjectUpdateAnalyticsAccessLevelTest() {
        super(
                GitLabProjectUpdateAnalyticsAccessLevel.class,
                GitLabProjectUpdateAnalyticsAccessLevel::of,
                GitLabProjectUpdateAnalyticsAccessLevel::value,
                "unknown-value");
    }
}
