package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateReleasesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateReleasesAccessLevel> {

    GitLabProjectCreateReleasesAccessLevelTest() {
        super(
                GitLabProjectCreateReleasesAccessLevel.class,
                GitLabProjectCreateReleasesAccessLevel::of,
                GitLabProjectCreateReleasesAccessLevel::value,
                "unknown-value");
    }
}
