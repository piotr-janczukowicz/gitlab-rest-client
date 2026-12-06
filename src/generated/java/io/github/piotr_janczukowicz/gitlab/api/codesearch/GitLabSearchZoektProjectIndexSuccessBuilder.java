package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSearchZoektProjectIndexSuccessBuilder {

    private String jobId;

    private GitLabSearchZoektProjectIndexSuccessBuilder() {}

    public static GitLabSearchZoektProjectIndexSuccessBuilder builder() {
        return new GitLabSearchZoektProjectIndexSuccessBuilder();
    }

    public static GitLabSearchZoektProjectIndexSuccessBuilder builder(final GitLabSearchZoektProjectIndexSuccess from) {
        return new GitLabSearchZoektProjectIndexSuccessBuilder()
                .jobId(from.jobId());
    }

    public GitLabSearchZoektProjectIndexSuccessBuilder jobId(final String jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitLabSearchZoektProjectIndexSuccess build() {
        return new GitLabSearchZoektProjectIndexSuccess(jobId);
    }
}
