package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsUpdatePayloadBuilder {

    private Long labelId;
    private String name;
    private String newName;
    private String color;
    private String description;
    private Boolean archived;

    private GitLabGroupLabelsUpdatePayloadBuilder() {}

    public static GitLabGroupLabelsUpdatePayloadBuilder builder() {
        return new GitLabGroupLabelsUpdatePayloadBuilder();
    }

    public static GitLabGroupLabelsUpdatePayloadBuilder builder(final GitLabGroupLabelsUpdatePayload from) {
        return new GitLabGroupLabelsUpdatePayloadBuilder()
                .labelId(from.labelId())
                .name(from.name())
                .newName(from.newName())
                .color(from.color())
                .description(from.description())
                .archived(from.archived());
    }

    public GitLabGroupLabelsUpdatePayloadBuilder labelId(final Long labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabGroupLabelsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupLabelsUpdatePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabGroupLabelsUpdatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabGroupLabelsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLabelsUpdatePayloadBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelsUpdatePayload build() {
        return new GitLabGroupLabelsUpdatePayload(labelId, name, newName, color, description, archived);
    }
}
