package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListGroupSortTest extends AbstractClosedStringEnumTest<GitLabGroupListGroupSort> {

    GitLabGroupListGroupSortTest() {
        super(
                GitLabGroupListGroupSort.class,
                GitLabGroupListGroupSort::of,
                GitLabGroupListGroupSort::value,
                "unknown-value");
    }
}
