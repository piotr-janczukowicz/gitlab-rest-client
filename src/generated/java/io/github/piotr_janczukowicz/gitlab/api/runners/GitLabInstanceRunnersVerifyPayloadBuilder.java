package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersVerifyPayloadBuilder {

    private String token;
    private String systemId;
    private GitLabInstanceRunnersVerifyInfo info;

    private GitLabInstanceRunnersVerifyPayloadBuilder() {}

    public static GitLabInstanceRunnersVerifyPayloadBuilder builder() {
        return new GitLabInstanceRunnersVerifyPayloadBuilder();
    }

    public static GitLabInstanceRunnersVerifyPayloadBuilder builder(final GitLabInstanceRunnersVerifyPayload from) {
        return new GitLabInstanceRunnersVerifyPayloadBuilder()
                .token(from.token())
                .systemId(from.systemId())
                .info(from.info());
    }

    public GitLabInstanceRunnersVerifyPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersVerifyPayloadBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabInstanceRunnersVerifyPayloadBuilder info(final GitLabInstanceRunnersVerifyInfo info) {
        this.info = info;
        return this;
    }

    public GitLabInstanceRunnersVerifyPayload build() {
        return new GitLabInstanceRunnersVerifyPayload(token, systemId, info);
    }
}
