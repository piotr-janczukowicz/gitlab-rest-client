package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserAnalyticsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserAnalyticsAccessLevel> {

    GitLabProjectCreateUserAnalyticsAccessLevelTest() {
        super(
                GitLabProjectCreateUserAnalyticsAccessLevel.class,
                GitLabProjectCreateUserAnalyticsAccessLevel::of,
                GitLabProjectCreateUserAnalyticsAccessLevel::value,
                "unknown-value");
    }
}
