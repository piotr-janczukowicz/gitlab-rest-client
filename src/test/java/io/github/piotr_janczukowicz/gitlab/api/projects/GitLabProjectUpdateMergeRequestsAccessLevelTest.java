package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateMergeRequestsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateMergeRequestsAccessLevel> {

    GitLabProjectUpdateMergeRequestsAccessLevelTest() {
        super(
                GitLabProjectUpdateMergeRequestsAccessLevel.class,
                GitLabProjectUpdateMergeRequestsAccessLevel::of,
                GitLabProjectUpdateMergeRequestsAccessLevel::value,
                "unknown-value");
    }
}
