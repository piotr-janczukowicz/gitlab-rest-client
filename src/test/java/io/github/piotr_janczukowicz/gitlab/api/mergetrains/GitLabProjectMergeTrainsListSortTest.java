package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMergeTrainsListSortTest extends AbstractClosedStringEnumTest<GitLabProjectMergeTrainsListSort> {

    GitLabProjectMergeTrainsListSortTest() {
        super(
                GitLabProjectMergeTrainsListSort.class,
                GitLabProjectMergeTrainsListSort::of,
                GitLabProjectMergeTrainsListSort::value,
                "unknown-value");
    }
}
