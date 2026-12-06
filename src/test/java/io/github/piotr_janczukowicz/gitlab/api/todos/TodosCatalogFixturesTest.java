package io.github.piotr_janczukowicz.gitlab.api.todos;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TodosCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenTodosListFilterIsCopied() {
        final GitLabTodosListFilter fixture = TodosCatalogFixtures.todosListFilter();

        assertThat(GitLabTodosListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
