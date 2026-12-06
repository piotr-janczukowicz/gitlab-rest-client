package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesListOrderByTest extends AbstractClosedStringEnumTest<GitLabProjectPackagesListOrderBy> {

    GitLabProjectPackagesListOrderByTest() {
        super(
                GitLabProjectPackagesListOrderBy.class,
                GitLabProjectPackagesListOrderBy::of,
                GitLabProjectPackagesListOrderBy::value,
                "unknown-value");
    }
}
