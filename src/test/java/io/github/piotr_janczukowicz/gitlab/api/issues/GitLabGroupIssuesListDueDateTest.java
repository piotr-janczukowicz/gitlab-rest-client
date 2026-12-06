package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListDueDateTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListDueDate> {

    GitLabGroupIssuesListDueDateTest() {
        super(
                GitLabGroupIssuesListDueDate.class,
                GitLabGroupIssuesListDueDate::of,
                GitLabGroupIssuesListDueDate::value,
                "unknown-value");
    }
}
