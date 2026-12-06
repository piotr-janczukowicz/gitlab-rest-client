package io.github.piotr_janczukowicz.gitlab.api.keys;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGpgKeyBuilder {

    private Long id;
    private String key;
    private Instant createdAt;

    private GitLabGpgKeyBuilder() {}

    public static GitLabGpgKeyBuilder builder() {
        return new GitLabGpgKeyBuilder();
    }

    public static GitLabGpgKeyBuilder builder(final GitLabGpgKey from) {
        return new GitLabGpgKeyBuilder()
                .id(from.id())
                .key(from.key())
                .createdAt(from.createdAt());
    }

    public GitLabGpgKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGpgKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGpgKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGpgKey build() {
        return new GitLabGpgKey(id, key, createdAt);
    }
}
