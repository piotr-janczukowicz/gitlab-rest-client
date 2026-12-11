package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectFeatureFlagsCreatePayloadBuilder {

    private String name;
    private String description;
    private Boolean active;
    private String version;
    private List<GitLabProjectFeatureFlagsCreateStrategy> strategies;

    private GitLabProjectFeatureFlagsCreatePayloadBuilder() {}

    public static GitLabProjectFeatureFlagsCreatePayloadBuilder builder() {
        return new GitLabProjectFeatureFlagsCreatePayloadBuilder();
    }

    public static GitLabProjectFeatureFlagsCreatePayloadBuilder builder(final GitLabProjectFeatureFlagsCreatePayload from) {
        return new GitLabProjectFeatureFlagsCreatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .active(from.active())
                .version(from.version())
                .strategies(from.strategies());
    }

    public GitLabProjectFeatureFlagsCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectFeatureFlagsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectFeatureFlagsCreatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectFeatureFlagsCreatePayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectFeatureFlagsCreatePayloadBuilder strategies(final List<GitLabProjectFeatureFlagsCreateStrategy> strategies) {
        this.strategies = strategies;
        return this;
    }

    public GitLabProjectFeatureFlagsCreatePayload build() {
        return new GitLabProjectFeatureFlagsCreatePayload(name, description, active, version, strategies);
    }
}
