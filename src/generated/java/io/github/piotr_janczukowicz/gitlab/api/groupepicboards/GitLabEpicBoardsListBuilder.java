package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;

@Generated
public final class GitLabEpicBoardsListBuilder {

    private Long id;
    private GitLabLabelBasic label;
    private Integer position;
    private String listType;

    private GitLabEpicBoardsListBuilder() {}

    public static GitLabEpicBoardsListBuilder builder() {
        return new GitLabEpicBoardsListBuilder();
    }

    public static GitLabEpicBoardsListBuilder builder(final GitLabEpicBoardsList from) {
        return new GitLabEpicBoardsListBuilder()
                .id(from.id())
                .label(from.label())
                .position(from.position())
                .listType(from.listType());
    }

    public GitLabEpicBoardsListBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBoardsListBuilder label(final GitLabLabelBasic label) {
        this.label = label;
        return this;
    }

    public GitLabEpicBoardsListBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabEpicBoardsListBuilder listType(final String listType) {
        this.listType = listType;
        return this;
    }

    public GitLabEpicBoardsList build() {
        return new GitLabEpicBoardsList(id, label, position, listType);
    }
}
