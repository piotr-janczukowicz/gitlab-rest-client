package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsStatusBuilder {

    private Long id;
    private String name;
    private GitLabWorkItemsStatusIconName iconName;
    private String color;
    private Integer position;
    private String description;
    private GitLabWorkItemsStatusCategory category;

    private GitLabWorkItemsStatusBuilder() {}

    public static GitLabWorkItemsStatusBuilder builder() {
        return new GitLabWorkItemsStatusBuilder();
    }

    public static GitLabWorkItemsStatusBuilder builder(final GitLabWorkItemsStatus from) {
        return new GitLabWorkItemsStatusBuilder()
                .id(from.id())
                .name(from.name())
                .iconName(from.iconName())
                .color(from.color())
                .position(from.position())
                .description(from.description())
                .category(from.category());
    }

    public GitLabWorkItemsStatusBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsStatusBuilder iconName(final GitLabWorkItemsStatusIconName iconName) {
        this.iconName = iconName;
        return this;
    }

    public GitLabWorkItemsStatusBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemsStatusBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabWorkItemsStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemsStatusBuilder category(final GitLabWorkItemsStatusCategory category) {
        this.category = category;
        return this;
    }

    public GitLabWorkItemsStatus build() {
        return new GitLabWorkItemsStatus(id, name, iconName, color, position, description, category);
    }
}
