package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserProjectsListSortTest extends AbstractClosedStringEnumTest<GitLabUserProjectsListSort> {

    GitLabUserProjectsListSortTest() {
        super(
                GitLabUserProjectsListSort.class,
                GitLabUserProjectsListSort::of,
                GitLabUserProjectsListSort::value,
                "unknown-value");
    }
}
