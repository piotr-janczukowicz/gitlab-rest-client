package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesTimeEstimatePayloadBuilder {

    private String duration;

    private GitLabProjectIssuesTimeEstimatePayloadBuilder() {}

    public static GitLabProjectIssuesTimeEstimatePayloadBuilder builder() {
        return new GitLabProjectIssuesTimeEstimatePayloadBuilder();
    }

    public static GitLabProjectIssuesTimeEstimatePayloadBuilder builder(final GitLabProjectIssuesTimeEstimatePayload from) {
        return new GitLabProjectIssuesTimeEstimatePayloadBuilder()
                .duration(from.duration());
    }

    public GitLabProjectIssuesTimeEstimatePayloadBuilder duration(final String duration) {
        this.duration = duration;
        return this;
    }

    public GitLabProjectIssuesTimeEstimatePayload build() {
        return new GitLabProjectIssuesTimeEstimatePayload(duration);
    }
}
