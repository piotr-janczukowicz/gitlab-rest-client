package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiResourceGroupBuilder {

    private Long id;
    private String key;
    private String processMode;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabCiResourceGroupBuilder() {}

    public static GitLabCiResourceGroupBuilder builder() {
        return new GitLabCiResourceGroupBuilder();
    }

    public static GitLabCiResourceGroupBuilder builder(final GitLabCiResourceGroup from) {
        return new GitLabCiResourceGroupBuilder()
                .id(from.id())
                .key(from.key())
                .processMode(from.processMode())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabCiResourceGroupBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiResourceGroupBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabCiResourceGroupBuilder processMode(final String processMode) {
        this.processMode = processMode;
        return this;
    }

    public GitLabCiResourceGroupBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiResourceGroupBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiResourceGroup build() {
        return new GitLabCiResourceGroup(id, key, processMode, createdAt, updatedAt);
    }
}
