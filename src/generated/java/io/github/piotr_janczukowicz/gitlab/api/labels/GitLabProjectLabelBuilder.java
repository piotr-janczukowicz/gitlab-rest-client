package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelBuilder {

    private Long id;
    private String name;
    private String description;
    private String textColor;
    private String descriptionHtml;
    private String color;
    private Boolean archived;
    private Integer openIssuesCount;
    private Integer closedIssuesCount;
    private Integer openMergeRequestsCount;
    private Boolean subscribed;
    private Integer priority;
    private Boolean isProjectLabel;

    private GitLabProjectLabelBuilder() {}

    public static GitLabProjectLabelBuilder builder() {
        return new GitLabProjectLabelBuilder();
    }

    public static GitLabProjectLabelBuilder builder(final GitLabProjectLabel from) {
        return new GitLabProjectLabelBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .textColor(from.textColor())
                .descriptionHtml(from.descriptionHtml())
                .color(from.color())
                .archived(from.archived())
                .openIssuesCount(from.openIssuesCount())
                .closedIssuesCount(from.closedIssuesCount())
                .openMergeRequestsCount(from.openMergeRequestsCount())
                .subscribed(from.subscribed())
                .priority(from.priority())
                .isProjectLabel(from.isProjectLabel());
    }

    public GitLabProjectLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLabelBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabProjectLabelBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabProjectLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectLabelBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitLabProjectLabelBuilder closedIssuesCount(final Integer closedIssuesCount) {
        this.closedIssuesCount = closedIssuesCount;
        return this;
    }

    public GitLabProjectLabelBuilder openMergeRequestsCount(final Integer openMergeRequestsCount) {
        this.openMergeRequestsCount = openMergeRequestsCount;
        return this;
    }

    public GitLabProjectLabelBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabProjectLabelBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectLabelBuilder isProjectLabel(final Boolean isProjectLabel) {
        this.isProjectLabel = isProjectLabel;
        return this;
    }

    public GitLabProjectLabel build() {
        return new GitLabProjectLabel(id, name, description, textColor, descriptionHtml, color, archived, openIssuesCount, closedIssuesCount, openMergeRequestsCount, subscribed, priority, isProjectLabel);
    }
}
