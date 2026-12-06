package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesListPackageFilesOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesListPackageFilesOrderBy> {

    GitLabProjectPackagesListPackageFilesOrderByTest() {
        super(
                GitLabProjectPackagesListPackageFilesOrderBy.class,
                GitLabProjectPackagesListPackageFilesOrderBy::of,
                GitLabProjectPackagesListPackageFilesOrderBy::value,
                "unknown-value");
    }
}
