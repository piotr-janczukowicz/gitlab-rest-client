package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;

@Generated
public final class GitLabEpicBoardsListDetailsBuilder {

    private Long id;
    private GitLabLabelBasic label;
    private Integer position;
    private String listType;
    private Boolean collapsed;

    private GitLabEpicBoardsListDetailsBuilder() {}

    public static GitLabEpicBoardsListDetailsBuilder builder() {
        return new GitLabEpicBoardsListDetailsBuilder();
    }

    public static GitLabEpicBoardsListDetailsBuilder builder(final GitLabEpicBoardsListDetails from) {
        return new GitLabEpicBoardsListDetailsBuilder()
                .id(from.id())
                .label(from.label())
                .position(from.position())
                .listType(from.listType())
                .collapsed(from.collapsed());
    }

    public GitLabEpicBoardsListDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBoardsListDetailsBuilder label(final GitLabLabelBasic label) {
        this.label = label;
        return this;
    }

    public GitLabEpicBoardsListDetailsBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabEpicBoardsListDetailsBuilder listType(final String listType) {
        this.listType = listType;
        return this;
    }

    public GitLabEpicBoardsListDetailsBuilder collapsed(final Boolean collapsed) {
        this.collapsed = collapsed;
        return this;
    }

    public GitLabEpicBoardsListDetails build() {
        return new GitLabEpicBoardsListDetails(id, label, position, listType, collapsed);
    }
}
