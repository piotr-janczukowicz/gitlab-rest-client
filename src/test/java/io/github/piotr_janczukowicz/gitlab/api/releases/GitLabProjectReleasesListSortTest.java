package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectReleasesListSortTest extends AbstractClosedStringEnumTest<GitLabProjectReleasesListSort> {

    GitLabProjectReleasesListSortTest() {
        super(
                GitLabProjectReleasesListSort.class,
                GitLabProjectReleasesListSort::of,
                GitLabProjectReleasesListSort::value,
                "unknown-value");
    }
}
