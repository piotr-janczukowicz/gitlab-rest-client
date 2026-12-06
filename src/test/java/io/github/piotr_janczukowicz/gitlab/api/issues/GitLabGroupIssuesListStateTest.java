package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupIssuesListStateTest extends AbstractClosedStringEnumTest<GitLabGroupIssuesListState> {

    GitLabGroupIssuesListStateTest() {
        super(
                GitLabGroupIssuesListState.class,
                GitLabGroupIssuesListState::of,
                GitLabGroupIssuesListState::value,
                "unknown-value");
    }
}
