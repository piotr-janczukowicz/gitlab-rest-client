package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsPromotePayloadBuilder {

    private String name;

    private GitLabProjectLabelsPromotePayloadBuilder() {}

    public static GitLabProjectLabelsPromotePayloadBuilder builder() {
        return new GitLabProjectLabelsPromotePayloadBuilder();
    }

    public static GitLabProjectLabelsPromotePayloadBuilder builder(final GitLabProjectLabelsPromotePayload from) {
        return new GitLabProjectLabelsPromotePayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectLabelsPromotePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectLabelsPromotePayload build() {
        return new GitLabProjectLabelsPromotePayload(name);
    }
}
