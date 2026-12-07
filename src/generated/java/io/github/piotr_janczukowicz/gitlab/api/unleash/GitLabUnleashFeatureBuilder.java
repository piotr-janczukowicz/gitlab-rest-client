package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnleashFeatureBuilder {

    private String name;
    private String description;
    private Boolean enabled;

    private GitLabUnleashFeatureBuilder() {}

    public static GitLabUnleashFeatureBuilder builder() {
        return new GitLabUnleashFeatureBuilder();
    }

    public static GitLabUnleashFeatureBuilder builder(final GitLabUnleashFeature from) {
        return new GitLabUnleashFeatureBuilder()
                .name(from.name())
                .description(from.description())
                .enabled(from.enabled());
    }

    public GitLabUnleashFeatureBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUnleashFeatureBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUnleashFeatureBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUnleashFeature build() {
        return new GitLabUnleashFeature(name, description, enabled);
    }
}
