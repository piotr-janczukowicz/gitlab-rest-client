package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectRepositoriesListContributorsSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectRepositoriesListContributorsSort> {

    GitLabProjectRepositoriesListContributorsSortTest() {
        super(
                GitLabProjectRepositoriesListContributorsSort.class,
                GitLabProjectRepositoriesListContributorsSort::of,
                GitLabProjectRepositoriesListContributorsSort::value,
                "unknown-value");
    }
}
