package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabProjectPipelineRefTriggerPayloadBuilder {

    private String token;
    private Map<String, Object> variables;
    private Map<String, Object> inputs;

    private GitLabProjectPipelineRefTriggerPayloadBuilder() {}

    public static GitLabProjectPipelineRefTriggerPayloadBuilder builder() {
        return new GitLabProjectPipelineRefTriggerPayloadBuilder();
    }

    public static GitLabProjectPipelineRefTriggerPayloadBuilder builder(final GitLabProjectPipelineRefTriggerPayload from) {
        return new GitLabProjectPipelineRefTriggerPayloadBuilder()
                .token(from.token())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabProjectPipelineRefTriggerPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectPipelineRefTriggerPayloadBuilder variables(final Map<String, Object> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabProjectPipelineRefTriggerPayloadBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectPipelineRefTriggerPayload build() {
        return new GitLabProjectPipelineRefTriggerPayload(token, variables, inputs);
    }
}
