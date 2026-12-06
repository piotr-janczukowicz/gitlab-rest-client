package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListSortTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListSort> {

    GitLabGroupIssuesListSortTest() {
        super(
                GitLabGroupIssuesListSort.class,
                GitLabGroupIssuesListSort::of,
                GitLabGroupIssuesListSort::value,
                "unknown-value");
    }
}
