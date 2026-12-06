package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureDefinition;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureGate;
import java.util.List;

@Generated
public final class GitLabFeatureBuilder {

    private String name;
    private String state;
    private List<GitLabFeatureGate> gates;
    private GitLabFeatureDefinition definition;

    private GitLabFeatureBuilder() {}

    public static GitLabFeatureBuilder builder() {
        return new GitLabFeatureBuilder();
    }

    public static GitLabFeatureBuilder builder(final GitLabFeature from) {
        return new GitLabFeatureBuilder()
                .name(from.name())
                .state(from.state())
                .gates(from.gates())
                .definition(from.definition());
    }

    public GitLabFeatureBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabFeatureBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabFeatureBuilder gates(final List<GitLabFeatureGate> gates) {
        this.gates = gates;
        return this;
    }

    public GitLabFeatureBuilder definition(final GitLabFeatureDefinition definition) {
        this.definition = definition;
        return this;
    }

    public GitLabFeature build() {
        return new GitLabFeature(name, state, gates, definition);
    }
}
