package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder {

    private LocalDate expiresAt;

    private GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder() {}

    public static GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder builder() {
        return new GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder();
    }

    public static GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder builder(final GitLabGroupRotateManagePersonalAccessTokenPayload from) {
        return new GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupRotateManagePersonalAccessTokenPayload build() {
        return new GitLabGroupRotateManagePersonalAccessTokenPayload(expiresAt);
    }
}
