package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMlMlflowRunInfoBuilder {

    private String runId;
    private String runUuid;
    private String experimentId;
    private Instant startTime;
    private Instant endTime;
    private String runName;
    private String status;
    private String artifactUri;
    private String lifecycleStage;
    private String userId;

    private GitLabMlMlflowRunInfoBuilder() {}

    public static GitLabMlMlflowRunInfoBuilder builder() {
        return new GitLabMlMlflowRunInfoBuilder();
    }

    public static GitLabMlMlflowRunInfoBuilder builder(final GitLabMlMlflowRunInfo from) {
        return new GitLabMlMlflowRunInfoBuilder()
                .runId(from.runId())
                .runUuid(from.runUuid())
                .experimentId(from.experimentId())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .runName(from.runName())
                .status(from.status())
                .artifactUri(from.artifactUri())
                .lifecycleStage(from.lifecycleStage())
                .userId(from.userId());
    }

    public GitLabMlMlflowRunInfoBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder runUuid(final String runUuid) {
        this.runUuid = runUuid;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder experimentId(final String experimentId) {
        this.experimentId = experimentId;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder runName(final String runName) {
        this.runName = runName;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder artifactUri(final String artifactUri) {
        this.artifactUri = artifactUri;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder lifecycleStage(final String lifecycleStage) {
        this.lifecycleStage = lifecycleStage;
        return this;
    }

    public GitLabMlMlflowRunInfoBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabMlMlflowRunInfo build() {
        return new GitLabMlMlflowRunInfo(runId, runUuid, experimentId, startTime, endTime, runName, status, artifactUri, lifecycleStage, userId);
    }
}
