package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksUpdateUrlVariablePayloadBuilder {

    private String value;

    private GitLabSystemHooksUpdateUrlVariablePayloadBuilder() {}

    public static GitLabSystemHooksUpdateUrlVariablePayloadBuilder builder() {
        return new GitLabSystemHooksUpdateUrlVariablePayloadBuilder();
    }

    public static GitLabSystemHooksUpdateUrlVariablePayloadBuilder builder(final GitLabSystemHooksUpdateUrlVariablePayload from) {
        return new GitLabSystemHooksUpdateUrlVariablePayloadBuilder()
                .value(from.value());
    }

    public GitLabSystemHooksUpdateUrlVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksUpdateUrlVariablePayload build() {
        return new GitLabSystemHooksUpdateUrlVariablePayload(value);
    }
}
