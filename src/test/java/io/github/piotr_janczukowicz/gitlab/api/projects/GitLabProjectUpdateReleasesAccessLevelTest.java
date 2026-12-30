package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateReleasesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateReleasesAccessLevel> {

    GitLabProjectUpdateReleasesAccessLevelTest() {
        super(
                GitLabProjectUpdateReleasesAccessLevel.class,
                GitLabProjectUpdateReleasesAccessLevel::of,
                GitLabProjectUpdateReleasesAccessLevel::value,
                "unknown-value");
    }
}
