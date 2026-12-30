package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserMergeRequestsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserMergeRequestsAccessLevel> {

    GitLabProjectCreateUserMergeRequestsAccessLevelTest() {
        super(
                GitLabProjectCreateUserMergeRequestsAccessLevel.class,
                GitLabProjectCreateUserMergeRequestsAccessLevel::of,
                GitLabProjectCreateUserMergeRequestsAccessLevel::value,
                "unknown-value");
    }
}
