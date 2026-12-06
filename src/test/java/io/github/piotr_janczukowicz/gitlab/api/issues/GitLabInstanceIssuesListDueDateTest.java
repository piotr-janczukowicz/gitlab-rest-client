package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListDueDateTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListDueDate> {

    GitLabInstanceIssuesListDueDateTest() {
        super(
                GitLabInstanceIssuesListDueDate.class,
                GitLabInstanceIssuesListDueDate::of,
                GitLabInstanceIssuesListDueDate::value,
                "unknown-value");
    }
}
