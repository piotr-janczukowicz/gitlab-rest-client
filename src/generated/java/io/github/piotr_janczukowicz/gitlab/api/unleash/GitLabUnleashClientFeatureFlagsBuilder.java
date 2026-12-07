package io.github.piotr_janczukowicz.gitlab.api.unleash;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUnleashClientFeatureFlagsBuilder {

    private Integer version;
    private List<GitLabUnleashFeature> features;

    private GitLabUnleashClientFeatureFlagsBuilder() {}

    public static GitLabUnleashClientFeatureFlagsBuilder builder() {
        return new GitLabUnleashClientFeatureFlagsBuilder();
    }

    public static GitLabUnleashClientFeatureFlagsBuilder builder(final GitLabUnleashClientFeatureFlags from) {
        return new GitLabUnleashClientFeatureFlagsBuilder()
                .version(from.version())
                .features(from.features());
    }

    public GitLabUnleashClientFeatureFlagsBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabUnleashClientFeatureFlagsBuilder features(final List<GitLabUnleashFeature> features) {
        this.features = features;
        return this;
    }

    public GitLabUnleashClientFeatureFlags build() {
        return new GitLabUnleashClientFeatureFlags(version, features);
    }
}
