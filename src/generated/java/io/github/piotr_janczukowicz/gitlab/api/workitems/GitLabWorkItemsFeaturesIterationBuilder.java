package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIteration;

@Generated
public final class GitLabWorkItemsFeaturesIterationBuilder {

    private GitLabIteration iteration;

    private GitLabWorkItemsFeaturesIterationBuilder() {}

    public static GitLabWorkItemsFeaturesIterationBuilder builder() {
        return new GitLabWorkItemsFeaturesIterationBuilder();
    }

    public static GitLabWorkItemsFeaturesIterationBuilder builder(final GitLabWorkItemsFeaturesIteration from) {
        return new GitLabWorkItemsFeaturesIterationBuilder()
                .iteration(from.iteration());
    }

    public GitLabWorkItemsFeaturesIterationBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabWorkItemsFeaturesIteration build() {
        return new GitLabWorkItemsFeaturesIteration(iteration);
    }
}
