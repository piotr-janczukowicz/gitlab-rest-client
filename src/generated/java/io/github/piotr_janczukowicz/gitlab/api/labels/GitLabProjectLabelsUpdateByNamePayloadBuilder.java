package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsUpdateByNamePayloadBuilder {

    private String newName;
    private String color;
    private String description;
    private Boolean archived;
    private Integer priority;

    private GitLabProjectLabelsUpdateByNamePayloadBuilder() {}

    public static GitLabProjectLabelsUpdateByNamePayloadBuilder builder() {
        return new GitLabProjectLabelsUpdateByNamePayloadBuilder();
    }

    public static GitLabProjectLabelsUpdateByNamePayloadBuilder builder(final GitLabProjectLabelsUpdateByNamePayload from) {
        return new GitLabProjectLabelsUpdateByNamePayloadBuilder()
                .newName(from.newName())
                .color(from.color())
                .description(from.description())
                .archived(from.archived())
                .priority(from.priority());
    }

    public GitLabProjectLabelsUpdateByNamePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabProjectLabelsUpdateByNamePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabProjectLabelsUpdateByNamePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLabelsUpdateByNamePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelsUpdateByNamePayloadBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectLabelsUpdateByNamePayload build() {
        return new GitLabProjectLabelsUpdateByNamePayload(newName, color, description, archived, priority);
    }
}
