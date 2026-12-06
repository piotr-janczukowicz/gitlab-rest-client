package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectReleasesListOrderByTest extends AbstractClosedStringEnumTest<GitLabProjectReleasesListOrderBy> {

    GitLabProjectReleasesListOrderByTest() {
        super(
                GitLabProjectReleasesListOrderBy.class,
                GitLabProjectReleasesListOrderBy::of,
                GitLabProjectReleasesListOrderBy::value,
                "unknown-value");
    }
}
