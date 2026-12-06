package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupAccessTokensRotateSelfPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabGroupAccessTokensRotateSelfPayloadBuilder() {}

    public static GitLabGroupAccessTokensRotateSelfPayloadBuilder builder() {
        return new GitLabGroupAccessTokensRotateSelfPayloadBuilder();
    }

    public static GitLabGroupAccessTokensRotateSelfPayloadBuilder builder(final GitLabGroupAccessTokensRotateSelfPayload from) {
        return new GitLabGroupAccessTokensRotateSelfPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupAccessTokensRotateSelfPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupAccessTokensRotateSelfPayload build() {
        return new GitLabGroupAccessTokensRotateSelfPayload(expiresAt);
    }
}
