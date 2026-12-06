package io.github.piotr_janczukowicz.gitlab.api.todos;

public final class TodosCatalogFixtures {

    private TodosCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabTodosListFilter todosListFilter() {
        return GitLabTodosListFilterBuilder.builder()
                .action(GitLabTodosListAction.ASSIGNED)
                .authorId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .state(GitLabTodosListState.PENDING)
                .type(GitLabTodosListType.COMMIT)
                .build();
    }
}
