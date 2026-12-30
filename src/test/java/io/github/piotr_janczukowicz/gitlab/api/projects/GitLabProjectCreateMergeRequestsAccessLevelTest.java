package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateMergeRequestsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateMergeRequestsAccessLevel> {

    GitLabProjectCreateMergeRequestsAccessLevelTest() {
        super(
                GitLabProjectCreateMergeRequestsAccessLevel.class,
                GitLabProjectCreateMergeRequestsAccessLevel::of,
                GitLabProjectCreateMergeRequestsAccessLevel::value,
                "unknown-value");
    }
}
