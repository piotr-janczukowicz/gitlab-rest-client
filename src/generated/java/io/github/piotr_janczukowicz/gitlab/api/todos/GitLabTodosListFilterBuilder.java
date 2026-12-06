package io.github.piotr_janczukowicz.gitlab.api.todos;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTodosListFilterBuilder {

    private GitLabTodosListAction action;
    private Long authorId;
    private Long projectId;
    private Long groupId;
    private GitLabTodosListState state;
    private GitLabTodosListType type;

    private GitLabTodosListFilterBuilder() {}

    public static GitLabTodosListFilterBuilder builder() {
        return new GitLabTodosListFilterBuilder();
    }

    public static GitLabTodosListFilterBuilder builder(final GitLabTodosListFilter from) {
        return new GitLabTodosListFilterBuilder()
                .action(from.action())
                .authorId(from.authorId())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .state(from.state())
                .type(from.type());
    }

    public GitLabTodosListFilterBuilder action(final GitLabTodosListAction action) {
        this.action = action;
        return this;
    }

    public GitLabTodosListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabTodosListFilterBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabTodosListFilterBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabTodosListFilterBuilder state(final GitLabTodosListState state) {
        this.state = state;
        return this;
    }

    public GitLabTodosListFilterBuilder type(final GitLabTodosListType type) {
        this.type = type;
        return this;
    }

    public GitLabTodosListFilter build() {
        return new GitLabTodosListFilter(action, authorId, projectId, groupId, state, type);
    }
}
