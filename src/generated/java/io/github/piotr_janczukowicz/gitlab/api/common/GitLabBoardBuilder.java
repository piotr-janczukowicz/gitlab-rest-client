package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabBoardBuilder {

    private Long id;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private GitLabBasicProjectDetails project;
    private List<GitLabList> lists;
    private GitLabBasicGroupDetails group;
    private Map<String, Object> milestone;
    private GitLabUserBasic assignee;
    private List<GitLabLabelBasic> labels;
    private Integer weight;

    private GitLabBoardBuilder() {}

    public static GitLabBoardBuilder builder() {
        return new GitLabBoardBuilder();
    }

    public static GitLabBoardBuilder builder(final GitLabBoard from) {
        return new GitLabBoardBuilder()
                .id(from.id())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .project(from.project())
                .lists(from.lists())
                .group(from.group())
                .milestone(from.milestone())
                .assignee(from.assignee())
                .labels(from.labels())
                .weight(from.weight());
    }

    public GitLabBoardBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBoardBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBoardBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabBoardBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabBoardBuilder project(final GitLabBasicProjectDetails project) {
        this.project = project;
        return this;
    }

    public GitLabBoardBuilder lists(final List<GitLabList> lists) {
        this.lists = lists;
        return this;
    }

    public GitLabBoardBuilder group(final GitLabBasicGroupDetails group) {
        this.group = group;
        return this;
    }

    public GitLabBoardBuilder milestone(final Map<String, Object> milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabBoardBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabBoardBuilder labels(final List<GitLabLabelBasic> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabBoardBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabBoard build() {
        return new GitLabBoard(id, name, hideBacklogList, hideClosedList, project, lists, group, milestone, assignee, labels, weight);
    }
}
