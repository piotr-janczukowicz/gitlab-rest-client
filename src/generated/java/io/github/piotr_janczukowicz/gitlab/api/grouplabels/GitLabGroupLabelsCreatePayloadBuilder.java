package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsCreatePayloadBuilder {

    private String name;
    private String color;
    private String description;
    private Boolean archived;

    private GitLabGroupLabelsCreatePayloadBuilder() {}

    public static GitLabGroupLabelsCreatePayloadBuilder builder() {
        return new GitLabGroupLabelsCreatePayloadBuilder();
    }

    public static GitLabGroupLabelsCreatePayloadBuilder builder(final GitLabGroupLabelsCreatePayload from) {
        return new GitLabGroupLabelsCreatePayloadBuilder()
                .name(from.name())
                .color(from.color())
                .description(from.description())
                .archived(from.archived());
    }

    public GitLabGroupLabelsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupLabelsCreatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupLabelsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLabelsCreatePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelsCreatePayload build() {
        return new GitLabGroupLabelsCreatePayload(name, color, description, archived);
    }
}
