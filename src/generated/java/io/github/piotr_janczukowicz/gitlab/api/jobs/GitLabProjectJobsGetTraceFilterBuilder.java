package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobsGetTraceFilterBuilder {

    private Integer byteOffset;
    private Integer byteLimit;

    private GitLabProjectJobsGetTraceFilterBuilder() {}

    public static GitLabProjectJobsGetTraceFilterBuilder builder() {
        return new GitLabProjectJobsGetTraceFilterBuilder();
    }

    public static GitLabProjectJobsGetTraceFilterBuilder builder(final GitLabProjectJobsGetTraceFilter from) {
        return new GitLabProjectJobsGetTraceFilterBuilder()
                .byteOffset(from.byteOffset())
                .byteLimit(from.byteLimit());
    }

    public GitLabProjectJobsGetTraceFilterBuilder byteOffset(final Integer byteOffset) {
        this.byteOffset = byteOffset;
        return this;
    }

    public GitLabProjectJobsGetTraceFilterBuilder byteLimit(final Integer byteLimit) {
        this.byteLimit = byteLimit;
        return this;
    }

    public GitLabProjectJobsGetTraceFilter build() {
        return new GitLabProjectJobsGetTraceFilter(byteOffset, byteLimit);
    }
}
