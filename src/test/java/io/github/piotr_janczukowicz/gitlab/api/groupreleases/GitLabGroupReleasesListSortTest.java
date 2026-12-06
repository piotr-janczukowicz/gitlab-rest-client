package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupReleasesListSortTest extends AbstractClosedStringEnumTest<GitLabGroupReleasesListSort> {

    GitLabGroupReleasesListSortTest() {
        super(
                GitLabGroupReleasesListSort.class,
                GitLabGroupReleasesListSort::of,
                GitLabGroupReleasesListSort::value,
                "unknown-value");
    }
}
