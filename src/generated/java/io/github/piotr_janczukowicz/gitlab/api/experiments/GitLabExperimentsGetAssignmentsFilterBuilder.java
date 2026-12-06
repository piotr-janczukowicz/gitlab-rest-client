package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabExperimentsGetAssignmentsFilterBuilder {

    private Map<String, Object> context;

    private GitLabExperimentsGetAssignmentsFilterBuilder() {}

    public static GitLabExperimentsGetAssignmentsFilterBuilder builder() {
        return new GitLabExperimentsGetAssignmentsFilterBuilder();
    }

    public static GitLabExperimentsGetAssignmentsFilterBuilder builder(final GitLabExperimentsGetAssignmentsFilter from) {
        return new GitLabExperimentsGetAssignmentsFilterBuilder()
                .context(from.context());
    }

    public GitLabExperimentsGetAssignmentsFilterBuilder context(final Map<String, Object> context) {
        this.context = context;
        return this;
    }

    public GitLabExperimentsGetAssignmentsFilter build() {
        return new GitLabExperimentsGetAssignmentsFilter(context);
    }
}
