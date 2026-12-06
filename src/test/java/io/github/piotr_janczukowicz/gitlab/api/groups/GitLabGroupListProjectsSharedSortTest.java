package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListProjectsSharedSortTest extends AbstractClosedStringEnumTest<GitLabGroupListProjectsSharedSort> {

    GitLabGroupListProjectsSharedSortTest() {
        super(
                GitLabGroupListProjectsSharedSort.class,
                GitLabGroupListProjectsSharedSort::of,
                GitLabGroupListProjectsSharedSort::value,
                "unknown-value");
    }
}
