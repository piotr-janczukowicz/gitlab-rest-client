package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectForksListSortTest extends AbstractClosedStringEnumTest<GitLabProjectForksListSort> {

    GitLabProjectForksListSortTest() {
        super(
                GitLabProjectForksListSort.class,
                GitLabProjectForksListSort::of,
                GitLabProjectForksListSort::value,
                "unknown-value");
    }
}
