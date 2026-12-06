package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabInstanceIssuesListStateTest extends AbstractClosedStringEnumTest<GitLabInstanceIssuesListState> {

    GitLabInstanceIssuesListStateTest() {
        super(
                GitLabInstanceIssuesListState.class,
                GitLabInstanceIssuesListState::of,
                GitLabInstanceIssuesListState::value,
                "unknown-value");
    }
}
