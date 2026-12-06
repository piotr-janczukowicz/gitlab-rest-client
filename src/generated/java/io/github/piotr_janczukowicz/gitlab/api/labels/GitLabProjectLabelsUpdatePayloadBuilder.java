package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsUpdatePayloadBuilder {

    private Long labelId;
    private String name;
    private String newName;
    private String color;
    private String description;
    private Boolean archived;
    private Integer priority;

    private GitLabProjectLabelsUpdatePayloadBuilder() {}

    public static GitLabProjectLabelsUpdatePayloadBuilder builder() {
        return new GitLabProjectLabelsUpdatePayloadBuilder();
    }

    public static GitLabProjectLabelsUpdatePayloadBuilder builder(final GitLabProjectLabelsUpdatePayload from) {
        return new GitLabProjectLabelsUpdatePayloadBuilder()
                .labelId(from.labelId())
                .name(from.name())
                .newName(from.newName())
                .color(from.color())
                .description(from.description())
                .archived(from.archived())
                .priority(from.priority());
    }

    public GitLabProjectLabelsUpdatePayloadBuilder labelId(final Long labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelsUpdatePayloadBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectLabelsUpdatePayload build() {
        return new GitLabProjectLabelsUpdatePayload(labelId, name, newName, color, description, archived, priority);
    }
}
