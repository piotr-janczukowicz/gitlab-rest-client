package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesStatusStatusObjectBuilder {

    private String id;
    private String name;
    private GitLabWorkItemsFeaturesStatusStatusObjectIconName iconName;
    private String color;
    private Integer position;
    private String description;
    private GitLabWorkItemsFeaturesStatusStatusObjectCategory category;

    private GitLabWorkItemsFeaturesStatusStatusObjectBuilder() {}

    public static GitLabWorkItemsFeaturesStatusStatusObjectBuilder builder() {
        return new GitLabWorkItemsFeaturesStatusStatusObjectBuilder();
    }

    public static GitLabWorkItemsFeaturesStatusStatusObjectBuilder builder(final GitLabWorkItemsFeaturesStatusStatusObject from) {
        return new GitLabWorkItemsFeaturesStatusStatusObjectBuilder()
                .id(from.id())
                .name(from.name())
                .iconName(from.iconName())
                .color(from.color())
                .position(from.position())
                .description(from.description())
                .category(from.category());
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder iconName(final GitLabWorkItemsFeaturesStatusStatusObjectIconName iconName) {
        this.iconName = iconName;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObjectBuilder category(final GitLabWorkItemsFeaturesStatusStatusObjectCategory category) {
        this.category = category;
        return this;
    }

    public GitLabWorkItemsFeaturesStatusStatusObject build() {
        return new GitLabWorkItemsFeaturesStatusStatusObject(id, name, iconName, color, position, description, category);
    }
}
