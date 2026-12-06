package io.github.piotr_janczukowicz.gitlab.api.todos;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodosListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabTodosListFilter filter = GitLabTodosListFilterBuilder.builder()
                .action(GitLabTodosListAction.ASSIGNED)
                .authorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .state(GitLabTodosListState.PENDING)
                .type(GitLabTodosListType.COMMIT)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("action", "assigned"),
                        Map.entry("author_id", "3000000000"),
                        Map.entry("project_id", "3000000000"),
                        Map.entry("group_id", "3000000000"),
                        Map.entry("state", "pending"),
                        Map.entry("type", "Commit"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabTodosListFilter filter = GitLabTodosListFilterBuilder.builder()
                .action(GitLabTodosListAction.ASSIGNED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("action", "assigned"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabTodosListFilter filter = GitLabTodosListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
