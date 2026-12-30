package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserReleasesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserReleasesAccessLevel> {

    GitLabProjectCreateUserReleasesAccessLevelTest() {
        super(
                GitLabProjectCreateUserReleasesAccessLevel.class,
                GitLabProjectCreateUserReleasesAccessLevel::of,
                GitLabProjectCreateUserReleasesAccessLevel::value,
                "unknown-value");
    }
}
