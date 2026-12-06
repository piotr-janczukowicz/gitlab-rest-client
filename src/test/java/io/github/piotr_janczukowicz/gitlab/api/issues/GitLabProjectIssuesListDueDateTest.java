package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListDueDateTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesListDueDate> {

    GitLabProjectIssuesListDueDateTest() {
        super(
                GitLabProjectIssuesListDueDate.class,
                GitLabProjectIssuesListDueDate::of,
                GitLabProjectIssuesListDueDate::value,
                "unknown-value");
    }
}
