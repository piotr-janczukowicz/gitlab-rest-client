package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelBuilder {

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

    private GitLabGroupLabelBuilder() {}

    public static GitLabGroupLabelBuilder builder() {
        return new GitLabGroupLabelBuilder();
    }

    public static GitLabGroupLabelBuilder builder(final GitLabGroupLabel from) {
        return new GitLabGroupLabelBuilder()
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
                .subscribed(from.subscribed());
    }

    public GitLabGroupLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupLabelBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLabelBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabGroupLabelBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabGroupLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupLabelBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitLabGroupLabelBuilder closedIssuesCount(final Integer closedIssuesCount) {
        this.closedIssuesCount = closedIssuesCount;
        return this;
    }

    public GitLabGroupLabelBuilder openMergeRequestsCount(final Integer openMergeRequestsCount) {
        this.openMergeRequestsCount = openMergeRequestsCount;
        return this;
    }

    public GitLabGroupLabelBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupLabel build() {
        return new GitLabGroupLabel(id, name, description, textColor, descriptionHtml, color, archived, openIssuesCount, closedIssuesCount, openMergeRequestsCount, subscribed);
    }
}
