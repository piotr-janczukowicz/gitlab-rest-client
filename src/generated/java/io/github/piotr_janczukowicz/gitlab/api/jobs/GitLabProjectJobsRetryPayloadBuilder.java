package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectJobsRetryPayloadBuilder {

    private Map<String, Object> inputs;

    private GitLabProjectJobsRetryPayloadBuilder() {}

    public static GitLabProjectJobsRetryPayloadBuilder builder() {
        return new GitLabProjectJobsRetryPayloadBuilder();
    }

    public static GitLabProjectJobsRetryPayloadBuilder builder(final GitLabProjectJobsRetryPayload from) {
        return new GitLabProjectJobsRetryPayloadBuilder()
                .inputs(from.inputs());
    }

    public GitLabProjectJobsRetryPayloadBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectJobsRetryPayload build() {
        return new GitLabProjectJobsRetryPayload(inputs);
    }
}
