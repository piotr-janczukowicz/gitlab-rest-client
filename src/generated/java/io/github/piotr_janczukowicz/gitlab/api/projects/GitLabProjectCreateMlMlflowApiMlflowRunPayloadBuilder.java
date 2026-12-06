package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder {

    private long experimentId;
    private Instant startTime;
    private String userId;
    private List<GitLabProjectCreateMlMlflowApiMlflowRunTag> tags;
    private String runName;

    private GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder() {}

    public static GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder builder() {
        return new GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder();
    }

    public static GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder builder(final GitLabProjectCreateMlMlflowApiMlflowRunPayload from) {
        return new GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder()
                .experimentId(from.experimentId())
                .startTime(from.startTime())
                .userId(from.userId())
                .tags(from.tags())
                .runName(from.runName());
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder experimentId(final long experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder tags(final List<GitLabProjectCreateMlMlflowApiMlflowRunTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder runName(final String runName) {
        this.runName = runName;
        return this;
    }

    public GitLabProjectCreateMlMlflowApiMlflowRunPayload build() {
        return new GitLabProjectCreateMlMlflowApiMlflowRunPayload(experimentId, startTime, userId, tags, runName);
    }
}
