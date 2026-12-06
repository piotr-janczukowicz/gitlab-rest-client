package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder {

    private String key;
    private String value;
    private GitLabVariableType variableType;

    private GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder() {}

    public static GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder builder() {
        return new GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder();
    }

    public static GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder builder(final GitLabProjectPipelineSchedulesCreateVariablePayload from) {
        return new GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder()
                .key(from.key())
                .value(from.value())
                .variableType(from.variableType());
    }

    public GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreateVariablePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabProjectPipelineSchedulesCreateVariablePayload build() {
        return new GitLabProjectPipelineSchedulesCreateVariablePayload(key, value, variableType);
    }
}
