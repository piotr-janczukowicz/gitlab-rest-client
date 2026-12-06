package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder {

    private String token;

    private GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder() {}

    public static GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder builder() {
        return new GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder();
    }

    public static GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder builder(final GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter from) {
        return new GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder()
                .token(from.token());
    }

    public GitLabInstanceJobsGetRuntimeEnvironmentKeyFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter build() {
        return new GitLabInstanceJobsGetRuntimeEnvironmentKeyFilter(token);
    }
}
