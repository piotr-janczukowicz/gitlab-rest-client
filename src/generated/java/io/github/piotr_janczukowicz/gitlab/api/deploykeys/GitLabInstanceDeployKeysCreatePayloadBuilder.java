package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceDeployKeysCreatePayloadBuilder {

    private String key;
    private String title;
    private Instant expiresAt;

    private GitLabInstanceDeployKeysCreatePayloadBuilder() {}

    public static GitLabInstanceDeployKeysCreatePayloadBuilder builder() {
        return new GitLabInstanceDeployKeysCreatePayloadBuilder();
    }

    public static GitLabInstanceDeployKeysCreatePayloadBuilder builder(final GitLabInstanceDeployKeysCreatePayload from) {
        return new GitLabInstanceDeployKeysCreatePayloadBuilder()
                .key(from.key())
                .title(from.title())
                .expiresAt(from.expiresAt());
    }

    public GitLabInstanceDeployKeysCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabInstanceDeployKeysCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabInstanceDeployKeysCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabInstanceDeployKeysCreatePayload build() {
        return new GitLabInstanceDeployKeysCreatePayload(key, title, expiresAt);
    }
}
