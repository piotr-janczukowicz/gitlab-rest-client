package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectIssuesListStateTest extends AbstractClosedStringEnumTest<GitLabProjectIssuesListState> {

    GitLabProjectIssuesListStateTest() {
        super(
                GitLabProjectIssuesListState.class,
                GitLabProjectIssuesListState::of,
                GitLabProjectIssuesListState::value,
                "unknown-value");
    }
}
