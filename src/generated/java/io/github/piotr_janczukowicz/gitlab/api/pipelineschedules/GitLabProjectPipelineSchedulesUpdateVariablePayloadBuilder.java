package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder {

    private String value;
    private GitLabVariableType variableType;

    private GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder() {}

    public static GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder builder() {
        return new GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder();
    }

    public static GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder builder(final GitLabProjectPipelineSchedulesUpdateVariablePayload from) {
        return new GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder()
                .value(from.value())
                .variableType(from.variableType());
    }

    public GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdateVariablePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabProjectPipelineSchedulesUpdateVariablePayload build() {
        return new GitLabProjectPipelineSchedulesUpdateVariablePayload(value, variableType);
    }
}
