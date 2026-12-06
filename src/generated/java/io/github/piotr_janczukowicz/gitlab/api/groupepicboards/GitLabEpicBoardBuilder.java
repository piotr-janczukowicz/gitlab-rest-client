package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;
import java.util.List;

@Generated
public final class GitLabEpicBoardBuilder {

    private Long id;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private GitLabBasicGroupDetails group;
    private List<GitLabLabelBasic> labels;
    private List<GitLabEpicBoardsList> lists;

    private GitLabEpicBoardBuilder() {}

    public static GitLabEpicBoardBuilder builder() {
        return new GitLabEpicBoardBuilder();
    }

    public static GitLabEpicBoardBuilder builder(final GitLabEpicBoard from) {
        return new GitLabEpicBoardBuilder()
                .id(from.id())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .group(from.group())
                .labels(from.labels())
                .lists(from.lists());
    }

    public GitLabEpicBoardBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBoardBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEpicBoardBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabEpicBoardBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabEpicBoardBuilder group(final GitLabBasicGroupDetails group) {
        this.group = group;
        return this;
    }

    public GitLabEpicBoardBuilder labels(final List<GitLabLabelBasic> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabEpicBoardBuilder lists(final List<GitLabEpicBoardsList> lists) {
        this.lists = lists;
        return this;
    }

    public GitLabEpicBoard build() {
        return new GitLabEpicBoard(id, name, hideBacklogList, hideClosedList, group, labels, lists);
    }
}
