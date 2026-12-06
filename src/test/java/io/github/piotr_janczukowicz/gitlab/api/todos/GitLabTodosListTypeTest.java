package io.github.piotr_janczukowicz.gitlab.api.todos;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTodosListTypeTest extends AbstractClosedStringEnumTest<GitLabTodosListType> {

    GitLabTodosListTypeTest() {
        super(GitLabTodosListType.class, GitLabTodosListType::of, GitLabTodosListType::value, "unknown-value");
    }
}
