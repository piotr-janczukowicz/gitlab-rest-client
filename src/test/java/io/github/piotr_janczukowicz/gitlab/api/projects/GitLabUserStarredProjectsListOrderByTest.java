package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserStarredProjectsListOrderByTest
        extends AbstractClosedStringEnumTest<GitLabUserStarredProjectsListOrderBy> {

    GitLabUserStarredProjectsListOrderByTest() {
        super(
                GitLabUserStarredProjectsListOrderBy.class,
                GitLabUserStarredProjectsListOrderBy::of,
                GitLabUserStarredProjectsListOrderBy::value,
                "unknown-value");
    }
}
