package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabProjectPipelinesCreateVariableBuilder {

    private String key;
    private String value;
    private GitLabVariableType variableType;

    private GitLabProjectPipelinesCreateVariableBuilder() {}

    public static GitLabProjectPipelinesCreateVariableBuilder builder() {
        return new GitLabProjectPipelinesCreateVariableBuilder();
    }

    public static GitLabProjectPipelinesCreateVariableBuilder builder(final GitLabProjectPipelinesCreateVariable from) {
        return new GitLabProjectPipelinesCreateVariableBuilder()
                .key(from.key())
                .value(from.value())
                .variableType(from.variableType());
    }

    public GitLabProjectPipelinesCreateVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectPipelinesCreateVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectPipelinesCreateVariableBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabProjectPipelinesCreateVariable build() {
        return new GitLabProjectPipelinesCreateVariable(key, value, variableType);
    }
}
