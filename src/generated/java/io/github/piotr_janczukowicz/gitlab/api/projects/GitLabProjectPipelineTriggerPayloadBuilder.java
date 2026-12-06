package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectPipelineTriggerPayloadBuilder {

    private String token;
    private Map<String, Object> variables;
    private Map<String, Object> inputs;

    private GitLabProjectPipelineTriggerPayloadBuilder() {}

    public static GitLabProjectPipelineTriggerPayloadBuilder builder() {
        return new GitLabProjectPipelineTriggerPayloadBuilder();
    }

    public static GitLabProjectPipelineTriggerPayloadBuilder builder(final GitLabProjectPipelineTriggerPayload from) {
        return new GitLabProjectPipelineTriggerPayloadBuilder()
                .token(from.token())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabProjectPipelineTriggerPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectPipelineTriggerPayloadBuilder variables(final Map<String, Object> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabProjectPipelineTriggerPayloadBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectPipelineTriggerPayload build() {
        return new GitLabProjectPipelineTriggerPayload(token, variables, inputs);
    }
}
