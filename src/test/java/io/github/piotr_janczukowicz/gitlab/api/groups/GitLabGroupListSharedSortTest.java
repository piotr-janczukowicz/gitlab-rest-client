package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListSharedSortTest extends AbstractClosedStringEnumTest<GitLabGroupListSharedSort> {

    GitLabGroupListSharedSortTest() {
        super(
                GitLabGroupListSharedSort.class,
                GitLabGroupListSharedSort::of,
                GitLabGroupListSharedSort::value,
                "unknown-value");
    }
}
