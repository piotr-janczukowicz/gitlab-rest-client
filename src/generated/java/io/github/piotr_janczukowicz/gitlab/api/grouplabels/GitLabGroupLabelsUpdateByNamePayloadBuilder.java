package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsUpdateByNamePayloadBuilder {

    private String newName;
    private String color;
    private String description;
    private Boolean archived;

    private GitLabGroupLabelsUpdateByNamePayloadBuilder() {}

    public static GitLabGroupLabelsUpdateByNamePayloadBuilder builder() {
        return new GitLabGroupLabelsUpdateByNamePayloadBuilder();
    }

    public static GitLabGroupLabelsUpdateByNamePayloadBuilder builder(final GitLabGroupLabelsUpdateByNamePayload from) {
        return new GitLabGroupLabelsUpdateByNamePayloadBuilder()
                .newName(from.newName())
                .color(from.color())
                .description(from.description())
                .archived(from.archived());
    }

    public GitLabGroupLabelsUpdateByNamePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabGroupLabelsUpdateByNamePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupLabelsUpdateByNamePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLabelsUpdateByNamePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelsUpdateByNamePayload build() {
        return new GitLabGroupLabelsUpdateByNamePayload(newName, color, description, archived);
    }
}
