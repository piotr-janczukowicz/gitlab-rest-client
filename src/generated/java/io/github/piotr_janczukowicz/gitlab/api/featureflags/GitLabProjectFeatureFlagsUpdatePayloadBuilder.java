package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectFeatureFlagsUpdatePayloadBuilder {

    private String name;
    private String description;
    private Boolean active;
    private List<GitLabProjectFeatureFlagsUpdateStrategy> strategies;

    private GitLabProjectFeatureFlagsUpdatePayloadBuilder() {}

    public static GitLabProjectFeatureFlagsUpdatePayloadBuilder builder() {
        return new GitLabProjectFeatureFlagsUpdatePayloadBuilder();
    }

    public static GitLabProjectFeatureFlagsUpdatePayloadBuilder builder(final GitLabProjectFeatureFlagsUpdatePayload from) {
        return new GitLabProjectFeatureFlagsUpdatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .active(from.active())
                .strategies(from.strategies());
    }

    public GitLabProjectFeatureFlagsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdatePayloadBuilder strategies(final List<GitLabProjectFeatureFlagsUpdateStrategy> strategies) {
        this.strategies = strategies;
        return this;
    }

    public GitLabProjectFeatureFlagsUpdatePayload build() {
        return new GitLabProjectFeatureFlagsUpdatePayload(name, description, active, strategies);
    }
}
