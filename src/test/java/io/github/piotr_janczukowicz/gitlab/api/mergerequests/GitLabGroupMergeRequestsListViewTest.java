package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListViewTest extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListView> {

    GitLabGroupMergeRequestsListViewTest() {
        super(
                GitLabGroupMergeRequestsListView.class,
                GitLabGroupMergeRequestsListView::of,
                GitLabGroupMergeRequestsListView::value,
                "unknown-value");
    }
}
