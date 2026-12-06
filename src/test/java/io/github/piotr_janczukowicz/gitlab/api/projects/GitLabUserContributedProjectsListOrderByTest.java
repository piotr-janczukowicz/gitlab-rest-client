package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserContributedProjectsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabUserContributedProjectsListOrderBy> {

    GitLabUserContributedProjectsListOrderByTest() {
        super(
                GitLabUserContributedProjectsListOrderBy.class,
                GitLabUserContributedProjectsListOrderBy::of,
                GitLabUserContributedProjectsListOrderBy::value,
                "unknown-value");
    }
}
