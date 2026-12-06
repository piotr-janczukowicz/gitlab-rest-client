package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupAccessTokensRotatePayloadBuilder {

    private LocalDate expiresAt;

    private GitLabGroupAccessTokensRotatePayloadBuilder() {}

    public static GitLabGroupAccessTokensRotatePayloadBuilder builder() {
        return new GitLabGroupAccessTokensRotatePayloadBuilder();
    }

    public static GitLabGroupAccessTokensRotatePayloadBuilder builder(final GitLabGroupAccessTokensRotatePayload from) {
        return new GitLabGroupAccessTokensRotatePayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupAccessTokensRotatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupAccessTokensRotatePayload build() {
        return new GitLabGroupAccessTokensRotatePayload(expiresAt);
    }
}
