package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserContributedProjectsListSortTest
        extends AbstractClosedStringEnumTest<GitLabUserContributedProjectsListSort> {

    GitLabUserContributedProjectsListSortTest() {
        super(
                GitLabUserContributedProjectsListSort.class,
                GitLabUserContributedProjectsListSort::of,
                GitLabUserContributedProjectsListSort::value,
                "unknown-value");
    }
}
