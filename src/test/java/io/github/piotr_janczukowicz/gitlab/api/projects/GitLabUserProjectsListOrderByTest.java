package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUserProjectsListOrderByTest extends AbstractClosedStringEnumTest<GitLabUserProjectsListOrderBy> {

    GitLabUserProjectsListOrderByTest() {
        super(
                GitLabUserProjectsListOrderBy.class,
                GitLabUserProjectsListOrderBy::of,
                GitLabUserProjectsListOrderBy::value,
                "unknown-value");
    }
}
