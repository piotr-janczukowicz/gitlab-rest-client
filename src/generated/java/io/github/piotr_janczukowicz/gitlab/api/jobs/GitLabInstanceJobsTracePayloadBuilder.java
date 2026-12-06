package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsTracePayloadBuilder {

    private String token;
    private Boolean debugTrace;

    private GitLabInstanceJobsTracePayloadBuilder() {}

    public static GitLabInstanceJobsTracePayloadBuilder builder() {
        return new GitLabInstanceJobsTracePayloadBuilder();
    }

    public static GitLabInstanceJobsTracePayloadBuilder builder(final GitLabInstanceJobsTracePayload from) {
        return new GitLabInstanceJobsTracePayloadBuilder()
                .token(from.token())
                .debugTrace(from.debugTrace());
    }

    public GitLabInstanceJobsTracePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsTracePayloadBuilder debugTrace(final Boolean debugTrace) {
        this.debugTrace = debugTrace;
        return this;
    }

    public GitLabInstanceJobsTracePayload build() {
        return new GitLabInstanceJobsTracePayload(token, debugTrace);
    }
}
