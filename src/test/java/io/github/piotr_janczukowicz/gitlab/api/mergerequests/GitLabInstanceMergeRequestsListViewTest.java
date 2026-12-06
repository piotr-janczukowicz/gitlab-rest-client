package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListViewTest
        extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListView> {

    GitLabInstanceMergeRequestsListViewTest() {
        super(
                GitLabInstanceMergeRequestsListView.class,
                GitLabInstanceMergeRequestsListView::of,
                GitLabInstanceMergeRequestsListView::value,
                "unknown-value");
    }
}
