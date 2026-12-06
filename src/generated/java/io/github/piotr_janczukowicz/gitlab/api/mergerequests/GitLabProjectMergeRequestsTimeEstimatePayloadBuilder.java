package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsTimeEstimatePayloadBuilder {

    private String duration;

    private GitLabProjectMergeRequestsTimeEstimatePayloadBuilder() {}

    public static GitLabProjectMergeRequestsTimeEstimatePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsTimeEstimatePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsTimeEstimatePayloadBuilder builder(final GitLabProjectMergeRequestsTimeEstimatePayload from) {
        return new GitLabProjectMergeRequestsTimeEstimatePayloadBuilder()
                .duration(from.duration());
    }

    public GitLabProjectMergeRequestsTimeEstimatePayloadBuilder duration(final String duration) {
        this.duration = duration;
        return this;
    }

    public GitLabProjectMergeRequestsTimeEstimatePayload build() {
        return new GitLabProjectMergeRequestsTimeEstimatePayload(duration);
    }
}
