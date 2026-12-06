package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTagsListSortTest extends AbstractClosedStringEnumTest<GitLabProjectTagsListSort> {

    GitLabProjectTagsListSortTest() {
        super(
                GitLabProjectTagsListSort.class,
                GitLabProjectTagsListSort::of,
                GitLabProjectTagsListSort::value,
                "unknown-value");
    }
}
