package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRepositoriesListContributorsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectRepositoriesListContributorsOrderBy> {

    GitLabProjectRepositoriesListContributorsOrderByTest() {
        super(
                GitLabProjectRepositoriesListContributorsOrderBy.class,
                GitLabProjectRepositoriesListContributorsOrderBy::of,
                GitLabProjectRepositoriesListContributorsOrderBy::value,
                "unknown-value");
    }
}
