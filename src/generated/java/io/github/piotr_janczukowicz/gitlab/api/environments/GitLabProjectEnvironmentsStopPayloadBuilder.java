package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEnvironmentsStopPayloadBuilder {

    private Boolean force;

    private GitLabProjectEnvironmentsStopPayloadBuilder() {}

    public static GitLabProjectEnvironmentsStopPayloadBuilder builder() {
        return new GitLabProjectEnvironmentsStopPayloadBuilder();
    }

    public static GitLabProjectEnvironmentsStopPayloadBuilder builder(final GitLabProjectEnvironmentsStopPayload from) {
        return new GitLabProjectEnvironmentsStopPayloadBuilder()
                .force(from.force());
    }

    public GitLabProjectEnvironmentsStopPayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabProjectEnvironmentsStopPayload build() {
        return new GitLabProjectEnvironmentsStopPayload(force);
    }
}
