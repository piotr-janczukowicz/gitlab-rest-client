package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListOrderByTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListOrderBy> {

    GitLabInstanceIssuesListOrderByTest() {
        super(
                GitLabInstanceIssuesListOrderBy.class,
                GitLabInstanceIssuesListOrderBy::of,
                GitLabInstanceIssuesListOrderBy::value,
                "unknown-value");
    }
}
