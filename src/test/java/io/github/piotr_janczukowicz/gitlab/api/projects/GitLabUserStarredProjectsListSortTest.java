package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserStarredProjectsListSortTest extends AbstractClosedStringEnumTest<GitLabUserStarredProjectsListSort> {

    GitLabUserStarredProjectsListSortTest() {
        super(
                GitLabUserStarredProjectsListSort.class,
                GitLabUserStarredProjectsListSort::of,
                GitLabUserStarredProjectsListSort::value,
                "unknown-value");
    }
}
