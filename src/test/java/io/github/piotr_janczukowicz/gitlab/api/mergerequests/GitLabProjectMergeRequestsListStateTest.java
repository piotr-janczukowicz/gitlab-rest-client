package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListStateTest
        extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListState> {

    GitLabProjectMergeRequestsListStateTest() {
        super(
                GitLabProjectMergeRequestsListState.class,
                GitLabProjectMergeRequestsListState::of,
                GitLabProjectMergeRequestsListState::value,
                "unknown-value");
    }
}
