package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCommitsListStatusesSortTest
        extends AbstractClosedStringEnumTest<GitLabProjectCommitsListStatusesSort> {

    GitLabProjectCommitsListStatusesSortTest() {
        super(
                GitLabProjectCommitsListStatusesSort.class,
                GitLabProjectCommitsListStatusesSort::of,
                GitLabProjectCommitsListStatusesSort::value,
                "unknown-value");
    }
}
