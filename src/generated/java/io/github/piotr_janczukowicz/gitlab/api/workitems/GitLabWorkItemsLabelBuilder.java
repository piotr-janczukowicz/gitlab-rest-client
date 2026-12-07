package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsLabelBuilder {

    private Long id;
    private String title;
    private String description;
    private String color;
    private String textColor;

    private GitLabWorkItemsLabelBuilder() {}

    public static GitLabWorkItemsLabelBuilder builder() {
        return new GitLabWorkItemsLabelBuilder();
    }

    public static GitLabWorkItemsLabelBuilder builder(final GitLabWorkItemsLabel from) {
        return new GitLabWorkItemsLabelBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .color(from.color())
                .textColor(from.textColor());
    }

    public GitLabWorkItemsLabelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsLabelBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemsLabelBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemsLabelBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemsLabelBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabWorkItemsLabel build() {
        return new GitLabWorkItemsLabel(id, title, description, color, textColor);
    }
}
