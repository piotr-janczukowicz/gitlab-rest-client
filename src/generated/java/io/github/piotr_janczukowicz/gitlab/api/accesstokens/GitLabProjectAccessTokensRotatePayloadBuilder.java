package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectAccessTokensRotatePayloadBuilder {

    private LocalDate expiresAt;

    private GitLabProjectAccessTokensRotatePayloadBuilder() {}

    public static GitLabProjectAccessTokensRotatePayloadBuilder builder() {
        return new GitLabProjectAccessTokensRotatePayloadBuilder();
    }

    public static GitLabProjectAccessTokensRotatePayloadBuilder builder(final GitLabProjectAccessTokensRotatePayload from) {
        return new GitLabProjectAccessTokensRotatePayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabProjectAccessTokensRotatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectAccessTokensRotatePayload build() {
        return new GitLabProjectAccessTokensRotatePayload(expiresAt);
    }
}
