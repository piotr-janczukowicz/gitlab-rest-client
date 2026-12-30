package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectListAiAgentIdentitiesFilterBuilder {

    private GitLabProjectListAiAgentIdentitiesStatus status;

    private GitLabProjectListAiAgentIdentitiesFilterBuilder() {}

    public static GitLabProjectListAiAgentIdentitiesFilterBuilder builder() {
        return new GitLabProjectListAiAgentIdentitiesFilterBuilder();
    }

    public static GitLabProjectListAiAgentIdentitiesFilterBuilder builder(final GitLabProjectListAiAgentIdentitiesFilter from) {
        return new GitLabProjectListAiAgentIdentitiesFilterBuilder()
                .status(from.status());
    }

    public GitLabProjectListAiAgentIdentitiesFilterBuilder status(final GitLabProjectListAiAgentIdentitiesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectListAiAgentIdentitiesFilter build() {
        return new GitLabProjectListAiAgentIdentitiesFilter(status);
    }
}
