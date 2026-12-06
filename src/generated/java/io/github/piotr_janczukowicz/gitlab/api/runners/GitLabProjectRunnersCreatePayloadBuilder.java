package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRunnersCreatePayloadBuilder {

    private long runnerId;

    private GitLabProjectRunnersCreatePayloadBuilder() {}

    public static GitLabProjectRunnersCreatePayloadBuilder builder() {
        return new GitLabProjectRunnersCreatePayloadBuilder();
    }

    public static GitLabProjectRunnersCreatePayloadBuilder builder(final GitLabProjectRunnersCreatePayload from) {
        return new GitLabProjectRunnersCreatePayloadBuilder()
                .runnerId(from.runnerId());
    }

    public GitLabProjectRunnersCreatePayloadBuilder runnerId(final long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitLabProjectRunnersCreatePayload build() {
        return new GitLabProjectRunnersCreatePayload(runnerId);
    }
}
