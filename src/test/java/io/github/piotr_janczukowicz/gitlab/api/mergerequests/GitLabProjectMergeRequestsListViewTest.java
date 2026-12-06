package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListViewTest extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListView> {

    GitLabProjectMergeRequestsListViewTest() {
        super(
                GitLabProjectMergeRequestsListView.class,
                GitLabProjectMergeRequestsListView::of,
                GitLabProjectMergeRequestsListView::value,
                "unknown-value");
    }
}
