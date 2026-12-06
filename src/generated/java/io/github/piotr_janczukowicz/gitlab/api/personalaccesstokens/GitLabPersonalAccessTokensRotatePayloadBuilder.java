package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabPersonalAccessTokensRotatePayloadBuilder {

    private LocalDate expiresAt;

    private GitLabPersonalAccessTokensRotatePayloadBuilder() {}

    public static GitLabPersonalAccessTokensRotatePayloadBuilder builder() {
        return new GitLabPersonalAccessTokensRotatePayloadBuilder();
    }

    public static GitLabPersonalAccessTokensRotatePayloadBuilder builder(final GitLabPersonalAccessTokensRotatePayload from) {
        return new GitLabPersonalAccessTokensRotatePayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabPersonalAccessTokensRotatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokensRotatePayload build() {
        return new GitLabPersonalAccessTokensRotatePayload(expiresAt);
    }
}
