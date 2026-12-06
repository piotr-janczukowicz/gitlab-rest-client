package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListDescendantGroupsSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupListDescendantGroupsSort> {

    GitLabGroupListDescendantGroupsSortTest() {
        super(
                GitLabGroupListDescendantGroupsSort.class,
                GitLabGroupListDescendantGroupsSort::of,
                GitLabGroupListDescendantGroupsSort::value,
                "unknown-value");
    }
}
