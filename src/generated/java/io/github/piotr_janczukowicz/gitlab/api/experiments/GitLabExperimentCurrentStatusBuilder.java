package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabFeatureGate;
import java.util.List;

@Generated
public final class GitLabExperimentCurrentStatusBuilder {

    private String state;
    private List<GitLabFeatureGate> gates;

    private GitLabExperimentCurrentStatusBuilder() {}

    public static GitLabExperimentCurrentStatusBuilder builder() {
        return new GitLabExperimentCurrentStatusBuilder();
    }

    public static GitLabExperimentCurrentStatusBuilder builder(final GitLabExperimentCurrentStatus from) {
        return new GitLabExperimentCurrentStatusBuilder()
                .state(from.state())
                .gates(from.gates());
    }

    public GitLabExperimentCurrentStatusBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabExperimentCurrentStatusBuilder gates(final List<GitLabFeatureGate> gates) {
        this.gates = gates;
        return this;
    }

    public GitLabExperimentCurrentStatus build() {
        return new GitLabExperimentCurrentStatus(state, gates);
    }
}
