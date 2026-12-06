package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSystemHooksUpdateCustomHeaderPayloadBuilder {

    private String value;

    private GitLabSystemHooksUpdateCustomHeaderPayloadBuilder() {}

    public static GitLabSystemHooksUpdateCustomHeaderPayloadBuilder builder() {
        return new GitLabSystemHooksUpdateCustomHeaderPayloadBuilder();
    }

    public static GitLabSystemHooksUpdateCustomHeaderPayloadBuilder builder(final GitLabSystemHooksUpdateCustomHeaderPayload from) {
        return new GitLabSystemHooksUpdateCustomHeaderPayloadBuilder()
                .value(from.value());
    }

    public GitLabSystemHooksUpdateCustomHeaderPayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSystemHooksUpdateCustomHeaderPayload build() {
        return new GitLabSystemHooksUpdateCustomHeaderPayload(value);
    }
}
