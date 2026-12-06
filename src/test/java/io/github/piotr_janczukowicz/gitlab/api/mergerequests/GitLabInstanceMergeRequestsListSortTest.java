package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceMergeRequestsListSortTest
        extends AbstractClosedStringEnumTest<GitLabInstanceMergeRequestsListSort> {

    GitLabInstanceMergeRequestsListSortTest() {
        super(
                GitLabInstanceMergeRequestsListSort.class,
                GitLabInstanceMergeRequestsListSort::of,
                GitLabInstanceMergeRequestsListSort::value,
                "unknown-value");
    }
}
