package io.github.piotr_janczukowicz.gitlab.api.todos;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTodosListActionTest extends AbstractClosedStringEnumTest<GitLabTodosListAction> {

    GitLabTodosListActionTest() {
        super(GitLabTodosListAction.class, GitLabTodosListAction::of, GitLabTodosListAction::value, "unknown-value");
    }
}
