package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerControllersCreatePayloadBuilder {

    private String description;
    private GitLabRunnerControllersCreateState state;

    private GitLabRunnerControllersCreatePayloadBuilder() {}

    public static GitLabRunnerControllersCreatePayloadBuilder builder() {
        return new GitLabRunnerControllersCreatePayloadBuilder();
    }

    public static GitLabRunnerControllersCreatePayloadBuilder builder(final GitLabRunnerControllersCreatePayload from) {
        return new GitLabRunnerControllersCreatePayloadBuilder()
                .description(from.description())
                .state(from.state());
    }

    public GitLabRunnerControllersCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRunnerControllersCreatePayloadBuilder state(final GitLabRunnerControllersCreateState state) {
        this.state = state;
        return this;
    }

    public GitLabRunnerControllersCreatePayload build() {
        return new GitLabRunnerControllersCreatePayload(description, state);
    }
}
