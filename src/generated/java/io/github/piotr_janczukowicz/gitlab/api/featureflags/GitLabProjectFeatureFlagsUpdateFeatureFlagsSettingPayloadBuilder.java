package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder {

    private GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole minimumRole;

    private GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder() {}

    public static GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder builder() {
        return new GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder();
    }

    public static GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder builder(final GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayload from) {
        return new GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder()
                .minimumRole(from.minimumRole());
    }

    public GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder minimumRole(final GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole minimumRole) {
        this.minimumRole = minimumRole;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayload build() {
        return new GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayload(minimumRole);
    }
}
