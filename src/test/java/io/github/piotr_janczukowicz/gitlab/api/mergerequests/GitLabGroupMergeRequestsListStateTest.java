package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListStateTest extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListState> {

    GitLabGroupMergeRequestsListStateTest() {
        super(
                GitLabGroupMergeRequestsListState.class,
                GitLabGroupMergeRequestsListState::of,
                GitLabGroupMergeRequestsListState::value,
                "unknown-value");
    }
}
