package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerControllerTokensCreatePayloadBuilder {

    private String description;

    private GitLabRunnerControllerTokensCreatePayloadBuilder() {}

    public static GitLabRunnerControllerTokensCreatePayloadBuilder builder() {
        return new GitLabRunnerControllerTokensCreatePayloadBuilder();
    }

    public static GitLabRunnerControllerTokensCreatePayloadBuilder builder(final GitLabRunnerControllerTokensCreatePayload from) {
        return new GitLabRunnerControllerTokensCreatePayloadBuilder()
                .description(from.description());
    }

    public GitLabRunnerControllerTokensCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRunnerControllerTokensCreatePayload build() {
        return new GitLabRunnerControllerTokensCreatePayload(description);
    }
}
