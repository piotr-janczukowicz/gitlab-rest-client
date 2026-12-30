package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAnalyticsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAnalyticsAccessLevel> {

    GitLabProjectCreateAnalyticsAccessLevelTest() {
        super(
                GitLabProjectCreateAnalyticsAccessLevel.class,
                GitLabProjectCreateAnalyticsAccessLevel::of,
                GitLabProjectCreateAnalyticsAccessLevel::value,
                "unknown-value");
    }
}
