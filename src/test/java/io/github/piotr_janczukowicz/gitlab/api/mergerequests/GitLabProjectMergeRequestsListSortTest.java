package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeRequestsListSortTest extends AbstractClosedStringEnumTest<GitLabProjectMergeRequestsListSort> {

    GitLabProjectMergeRequestsListSortTest() {
        super(
                GitLabProjectMergeRequestsListSort.class,
                GitLabProjectMergeRequestsListSort::of,
                GitLabProjectMergeRequestsListSort::value,
                "unknown-value");
    }
}
