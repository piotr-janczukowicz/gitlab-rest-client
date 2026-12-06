package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsCancelPayloadBuilder {

    private Boolean force;

    private GitLabProjectJobsCancelPayloadBuilder() {}

    public static GitLabProjectJobsCancelPayloadBuilder builder() {
        return new GitLabProjectJobsCancelPayloadBuilder();
    }

    public static GitLabProjectJobsCancelPayloadBuilder builder(final GitLabProjectJobsCancelPayload from) {
        return new GitLabProjectJobsCancelPayloadBuilder()
                .force(from.force());
    }

    public GitLabProjectJobsCancelPayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabProjectJobsCancelPayload build() {
        return new GitLabProjectJobsCancelPayload(force);
    }
}
