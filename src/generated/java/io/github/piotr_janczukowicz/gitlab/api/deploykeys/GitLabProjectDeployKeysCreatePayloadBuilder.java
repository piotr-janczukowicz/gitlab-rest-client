package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectDeployKeysCreatePayloadBuilder {

    private String key;
    private String title;
    private Boolean canPush;
    private Instant expiresAt;

    private GitLabProjectDeployKeysCreatePayloadBuilder() {}

    public static GitLabProjectDeployKeysCreatePayloadBuilder builder() {
        return new GitLabProjectDeployKeysCreatePayloadBuilder();
    }

    public static GitLabProjectDeployKeysCreatePayloadBuilder builder(final GitLabProjectDeployKeysCreatePayload from) {
        return new GitLabProjectDeployKeysCreatePayloadBuilder()
                .key(from.key())
                .title(from.title())
                .canPush(from.canPush())
                .expiresAt(from.expiresAt());
    }

    public GitLabProjectDeployKeysCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectDeployKeysCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectDeployKeysCreatePayloadBuilder canPush(final Boolean canPush) {
        this.canPush = canPush;
        return this;
    }

    public GitLabProjectDeployKeysCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectDeployKeysCreatePayload build() {
        return new GitLabProjectDeployKeysCreatePayload(key, title, canPush, expiresAt);
    }
}
