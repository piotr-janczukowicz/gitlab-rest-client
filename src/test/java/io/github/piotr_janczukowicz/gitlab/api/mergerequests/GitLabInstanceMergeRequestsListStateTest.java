package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListStateTest
        extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListState> {

    GitLabInstanceMergeRequestsListStateTest() {
        super(
                GitLabInstanceMergeRequestsListState.class,
                GitLabInstanceMergeRequestsListState::of,
                GitLabInstanceMergeRequestsListState::value,
                "unknown-value");
    }
}
