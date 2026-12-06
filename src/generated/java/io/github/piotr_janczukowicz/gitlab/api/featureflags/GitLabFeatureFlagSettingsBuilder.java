package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabFeatureFlagSettingsBuilder {

    private String minimumRole;

    private GitLabFeatureFlagSettingsBuilder() {}

    public static GitLabFeatureFlagSettingsBuilder builder() {
        return new GitLabFeatureFlagSettingsBuilder();
    }

    public static GitLabFeatureFlagSettingsBuilder builder(final GitLabFeatureFlagSettings from) {
        return new GitLabFeatureFlagSettingsBuilder()
                .minimumRole(from.minimumRole());
    }

    public GitLabFeatureFlagSettingsBuilder minimumRole(final String minimumRole) {
        this.minimumRole = minimumRole;
        return this;
    }

    public GitLabFeatureFlagSettings build() {
        return new GitLabFeatureFlagSettings(minimumRole);
    }
}
