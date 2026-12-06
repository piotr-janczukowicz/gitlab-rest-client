package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabExperimentsDeleteAssignmentFilterBuilder {

    private Map<String, Object> context;

    private GitLabExperimentsDeleteAssignmentFilterBuilder() {}

    public static GitLabExperimentsDeleteAssignmentFilterBuilder builder() {
        return new GitLabExperimentsDeleteAssignmentFilterBuilder();
    }

    public static GitLabExperimentsDeleteAssignmentFilterBuilder builder(final GitLabExperimentsDeleteAssignmentFilter from) {
        return new GitLabExperimentsDeleteAssignmentFilterBuilder()
                .context(from.context());
    }

    public GitLabExperimentsDeleteAssignmentFilterBuilder context(final Map<String, Object> context) {
        this.context = context;
        return this;
    }

    public GitLabExperimentsDeleteAssignmentFilter build() {
        return new GitLabExperimentsDeleteAssignmentFilter(context);
    }
}
