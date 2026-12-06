package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupRotateManageResourceAccessTokenPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabGroupRotateManageResourceAccessTokenPayloadBuilder() {}

    public static GitLabGroupRotateManageResourceAccessTokenPayloadBuilder builder() {
        return new GitLabGroupRotateManageResourceAccessTokenPayloadBuilder();
    }

    public static GitLabGroupRotateManageResourceAccessTokenPayloadBuilder builder(final GitLabGroupRotateManageResourceAccessTokenPayload from) {
        return new GitLabGroupRotateManageResourceAccessTokenPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupRotateManageResourceAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupRotateManageResourceAccessTokenPayload build() {
        return new GitLabGroupRotateManageResourceAccessTokenPayload(expiresAt);
    }
}
