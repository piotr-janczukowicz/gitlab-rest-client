package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabPersonalAccessTokensRotateSelfPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabPersonalAccessTokensRotateSelfPayloadBuilder() {}

    public static GitLabPersonalAccessTokensRotateSelfPayloadBuilder builder() {
        return new GitLabPersonalAccessTokensRotateSelfPayloadBuilder();
    }

    public static GitLabPersonalAccessTokensRotateSelfPayloadBuilder builder(final GitLabPersonalAccessTokensRotateSelfPayload from) {
        return new GitLabPersonalAccessTokensRotateSelfPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabPersonalAccessTokensRotateSelfPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokensRotateSelfPayload build() {
        return new GitLabPersonalAccessTokensRotateSelfPayload(expiresAt);
    }
}
