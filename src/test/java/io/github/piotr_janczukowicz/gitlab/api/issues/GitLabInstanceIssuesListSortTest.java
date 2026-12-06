package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListSortTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListSort> {

    GitLabInstanceIssuesListSortTest() {
        super(
                GitLabInstanceIssuesListSort.class,
                GitLabInstanceIssuesListSort::of,
                GitLabInstanceIssuesListSort::value,
                "unknown-value");
    }
}
