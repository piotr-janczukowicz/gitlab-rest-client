package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsAddSpentTimePayloadBuilder {

    private String duration;

    private GitLabProjectMergeRequestsAddSpentTimePayloadBuilder() {}

    public static GitLabProjectMergeRequestsAddSpentTimePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsAddSpentTimePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsAddSpentTimePayloadBuilder builder(final GitLabProjectMergeRequestsAddSpentTimePayload from) {
        return new GitLabProjectMergeRequestsAddSpentTimePayloadBuilder()
                .duration(from.duration());
    }

    public GitLabProjectMergeRequestsAddSpentTimePayloadBuilder duration(final String duration) {
        this.duration = duration;
        return this;
    }

    public GitLabProjectMergeRequestsAddSpentTimePayload build() {
        return new GitLabProjectMergeRequestsAddSpentTimePayload(duration);
    }
}
