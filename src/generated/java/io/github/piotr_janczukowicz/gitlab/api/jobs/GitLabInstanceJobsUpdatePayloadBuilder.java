package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsUpdatePayloadBuilder {

    private String token;
    private String state;
    private String checksum;
    private String failureReason;
    private GitLabInstanceJobsUpdateOutput output;
    private Integer exitCode;
    private String runtimeEnvironmentKey;

    private GitLabInstanceJobsUpdatePayloadBuilder() {}

    public static GitLabInstanceJobsUpdatePayloadBuilder builder() {
        return new GitLabInstanceJobsUpdatePayloadBuilder();
    }

    public static GitLabInstanceJobsUpdatePayloadBuilder builder(final GitLabInstanceJobsUpdatePayload from) {
        return new GitLabInstanceJobsUpdatePayloadBuilder()
                .token(from.token())
                .state(from.state())
                .checksum(from.checksum())
                .failureReason(from.failureReason())
                .output(from.output())
                .exitCode(from.exitCode())
                .runtimeEnvironmentKey(from.runtimeEnvironmentKey());
    }

    public GitLabInstanceJobsUpdatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder checksum(final String checksum) {
        this.checksum = checksum;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder failureReason(final String failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder output(final GitLabInstanceJobsUpdateOutput output) {
        this.output = output;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder exitCode(final Integer exitCode) {
        this.exitCode = exitCode;
        return this;
    }

    public GitLabInstanceJobsUpdatePayloadBuilder runtimeEnvironmentKey(final String runtimeEnvironmentKey) {
        this.runtimeEnvironmentKey = runtimeEnvironmentKey;
        return this;
    }

    public GitLabInstanceJobsUpdatePayload build() {
        return new GitLabInstanceJobsUpdatePayload(token, state, checksum, failureReason, output, exitCode, runtimeEnvironmentKey);
    }
}
