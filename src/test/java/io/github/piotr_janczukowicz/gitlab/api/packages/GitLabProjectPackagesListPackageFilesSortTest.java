package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesListPackageFilesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectPackagesListPackageFilesSort> {

    GitLabProjectPackagesListPackageFilesSortTest() {
        super(
                GitLabProjectPackagesListPackageFilesSort.class,
                GitLabProjectPackagesListPackageFilesSort::of,
                GitLabProjectPackagesListPackageFilesSort::value,
                "unknown-value");
    }
}
