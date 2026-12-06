package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMergeRequestsListSortTest extends AbstractClosedStringEnumTest<GitLabGroupMergeRequestsListSort> {

    GitLabGroupMergeRequestsListSortTest() {
        super(
                GitLabGroupMergeRequestsListSort.class,
                GitLabGroupMergeRequestsListSort::of,
                GitLabGroupMergeRequestsListSort::value,
                "unknown-value");
    }
}
