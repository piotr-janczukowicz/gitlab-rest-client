package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLabelBasicBuilder {

    private Long id;
    private String name;
    private String description;
    private String textColor;
    private String descriptionHtml;
    private String color;
    private Boolean archived;

    private GitLabLabelBasicBuilder() {}

    public static GitLabLabelBasicBuilder builder() {
        return new GitLabLabelBasicBuilder();
    }

    public static GitLabLabelBasicBuilder builder(final GitLabLabelBasic from) {
        return new GitLabLabelBasicBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .textColor(from.textColor())
                .descriptionHtml(from.descriptionHtml())
                .color(from.color())
                .archived(from.archived());
    }

    public GitLabLabelBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabLabelBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabLabelBasicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabLabelBasicBuilder textColor(final String textColor) {
        this.textColor = textColor;
        return this;
    }

    public GitLabLabelBasicBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabLabelBasicBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabLabelBasicBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabLabelBasic build() {
        return new GitLabLabelBasic(id, name, description, textColor, descriptionHtml, color, archived);
    }
}
