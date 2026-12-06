package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersVerifyPayloadBuilder {

    private String token;
    private String systemId;

    private GitLabInstanceRunnersVerifyPayloadBuilder() {}

    public static GitLabInstanceRunnersVerifyPayloadBuilder builder() {
        return new GitLabInstanceRunnersVerifyPayloadBuilder();
    }

    public static GitLabInstanceRunnersVerifyPayloadBuilder builder(final GitLabInstanceRunnersVerifyPayload from) {
        return new GitLabInstanceRunnersVerifyPayloadBuilder()
                .token(from.token())
                .systemId(from.systemId());
    }

    public GitLabInstanceRunnersVerifyPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersVerifyPayloadBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabInstanceRunnersVerifyPayload build() {
        return new GitLabInstanceRunnersVerifyPayload(token, systemId);
    }
}
