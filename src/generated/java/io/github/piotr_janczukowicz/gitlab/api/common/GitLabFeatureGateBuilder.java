package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabFeatureGateBuilder {

    private String key;
    private Integer value;

    private GitLabFeatureGateBuilder() {}

    public static GitLabFeatureGateBuilder builder() {
        return new GitLabFeatureGateBuilder();
    }

    public static GitLabFeatureGateBuilder builder(final GitLabFeatureGate from) {
        return new GitLabFeatureGateBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabFeatureGateBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabFeatureGateBuilder value(final Integer value) {
        this.value = value;
        return this;
    }

    public GitLabFeatureGate build() {
        return new GitLabFeatureGate(key, value);
    }
}
