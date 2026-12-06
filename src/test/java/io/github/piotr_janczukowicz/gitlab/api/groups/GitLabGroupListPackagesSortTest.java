package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupListPackagesSortTest extends AbstractClosedStringEnumTest<GitLabGroupListPackagesSort> {

    GitLabGroupListPackagesSortTest() {
        super(
                GitLabGroupListPackagesSort.class,
                GitLabGroupListPackagesSort::of,
                GitLabGroupListPackagesSort::value,
                "unknown-value");
    }
}
