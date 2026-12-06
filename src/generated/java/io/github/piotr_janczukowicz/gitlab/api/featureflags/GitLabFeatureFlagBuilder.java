package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabFeatureFlagBuilder {

    private String name;
    private String description;
    private Boolean active;
    private String version;
    private Instant createdAt;
    private Instant updatedAt;
    private List<GitLabFeatureFlagStrategy> strategies;

    private GitLabFeatureFlagBuilder() {}

    public static GitLabFeatureFlagBuilder builder() {
        return new GitLabFeatureFlagBuilder();
    }

    public static GitLabFeatureFlagBuilder builder(final GitLabFeatureFlag from) {
        return new GitLabFeatureFlagBuilder()
                .name(from.name())
                .description(from.description())
                .active(from.active())
                .version(from.version())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .strategies(from.strategies());
    }

    public GitLabFeatureFlagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureFlagBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabFeatureFlagBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabFeatureFlagBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabFeatureFlagBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabFeatureFlagBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabFeatureFlagBuilder strategies(final List<GitLabFeatureFlagStrategy> strategies) {
        this.strategies = strategies;
        return this;
    }

    public GitLabFeatureFlag build() {
        return new GitLabFeatureFlag(name, description, active, version, createdAt, updatedAt, strategies);
    }
}
