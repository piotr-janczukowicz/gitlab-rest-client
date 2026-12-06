package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectAccessTokensRotateSelfPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabProjectAccessTokensRotateSelfPayloadBuilder() {}

    public static GitLabProjectAccessTokensRotateSelfPayloadBuilder builder() {
        return new GitLabProjectAccessTokensRotateSelfPayloadBuilder();
    }

    public static GitLabProjectAccessTokensRotateSelfPayloadBuilder builder(final GitLabProjectAccessTokensRotateSelfPayload from) {
        return new GitLabProjectAccessTokensRotateSelfPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabProjectAccessTokensRotateSelfPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectAccessTokensRotateSelfPayload build() {
        return new GitLabProjectAccessTokensRotateSelfPayload(expiresAt);
    }
}
