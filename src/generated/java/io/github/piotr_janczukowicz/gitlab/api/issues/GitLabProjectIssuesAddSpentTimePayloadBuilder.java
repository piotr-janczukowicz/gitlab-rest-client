package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssuesAddSpentTimePayloadBuilder {

    private String duration;

    private GitLabProjectIssuesAddSpentTimePayloadBuilder() {}

    public static GitLabProjectIssuesAddSpentTimePayloadBuilder builder() {
        return new GitLabProjectIssuesAddSpentTimePayloadBuilder();
    }

    public static GitLabProjectIssuesAddSpentTimePayloadBuilder builder(final GitLabProjectIssuesAddSpentTimePayload from) {
        return new GitLabProjectIssuesAddSpentTimePayloadBuilder()
                .duration(from.duration());
    }

    public GitLabProjectIssuesAddSpentTimePayloadBuilder duration(final String duration) {
        this.duration = duration;
        return this;
    }

    public GitLabProjectIssuesAddSpentTimePayload build() {
        return new GitLabProjectIssuesAddSpentTimePayload(duration);
    }
}
