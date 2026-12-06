package io.github.piotr_janczukowicz.gitlab.api.todos;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTodosListStateTest extends AbstractClosedStringEnumTest<GitLabTodosListState> {

    GitLabTodosListStateTest() {
        super(GitLabTodosListState.class, GitLabTodosListState::of, GitLabTodosListState::value, "unknown-value");
    }
}
