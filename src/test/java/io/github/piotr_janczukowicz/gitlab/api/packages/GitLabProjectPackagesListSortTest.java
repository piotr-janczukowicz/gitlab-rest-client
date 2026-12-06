package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectPackagesListSortTest extends AbstractClosedStringEnumTest<GitLabProjectPackagesListSort> {

    GitLabProjectPackagesListSortTest() {
        super(
                GitLabProjectPackagesListSort.class,
                GitLabProjectPackagesListSort::of,
                GitLabProjectPackagesListSort::value,
                "unknown-value");
    }
}
