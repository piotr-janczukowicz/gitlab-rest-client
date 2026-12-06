package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListProjectsSortTest extends AbstractClosedStringEnumTest<GitLabGroupListProjectsSort> {

    GitLabGroupListProjectsSortTest() {
        super(
                GitLabGroupListProjectsSort.class,
                GitLabGroupListProjectsSort::of,
                GitLabGroupListProjectsSort::value,
                "unknown-value");
    }
}
