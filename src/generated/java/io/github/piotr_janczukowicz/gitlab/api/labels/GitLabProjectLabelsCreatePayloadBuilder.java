package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsCreatePayloadBuilder {

    private String name;
    private String color;
    private String description;
    private Boolean archived;
    private Integer priority;

    private GitLabProjectLabelsCreatePayloadBuilder() {}

    public static GitLabProjectLabelsCreatePayloadBuilder builder() {
        return new GitLabProjectLabelsCreatePayloadBuilder();
    }

    public static GitLabProjectLabelsCreatePayloadBuilder builder(final GitLabProjectLabelsCreatePayload from) {
        return new GitLabProjectLabelsCreatePayloadBuilder()
                .name(from.name())
                .color(from.color())
                .description(from.description())
                .archived(from.archived())
                .priority(from.priority());
    }

    public GitLabProjectLabelsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectLabelsCreatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectLabelsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLabelsCreatePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelsCreatePayloadBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectLabelsCreatePayload build() {
        return new GitLabProjectLabelsCreatePayload(name, color, description, archived, priority);
    }
}
