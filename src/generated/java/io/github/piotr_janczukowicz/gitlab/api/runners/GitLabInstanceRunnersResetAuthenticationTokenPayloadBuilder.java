package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder {

    private String token;
    private GitLabInstanceRunnersResetAuthenticationTokenInfo info;

    private GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder() {}

    public static GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder builder() {
        return new GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder builder(final GitLabInstanceRunnersResetAuthenticationTokenPayload from) {
        return new GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder()
                .token(from.token())
                .info(from.info());
    }

    public GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder info(final GitLabInstanceRunnersResetAuthenticationTokenInfo info) {
        this.info = info;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenPayload build() {
        return new GitLabInstanceRunnersResetAuthenticationTokenPayload(token, info);
    }
}
