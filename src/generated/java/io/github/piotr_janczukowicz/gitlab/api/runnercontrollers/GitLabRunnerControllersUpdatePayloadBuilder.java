package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnerControllersUpdatePayloadBuilder {

    private String description;
    private GitLabRunnerControllersUpdateState state;

    private GitLabRunnerControllersUpdatePayloadBuilder() {}

    public static GitLabRunnerControllersUpdatePayloadBuilder builder() {
        return new GitLabRunnerControllersUpdatePayloadBuilder();
    }

    public static GitLabRunnerControllersUpdatePayloadBuilder builder(final GitLabRunnerControllersUpdatePayload from) {
        return new GitLabRunnerControllersUpdatePayloadBuilder()
                .description(from.description())
                .state(from.state());
    }

    public GitLabRunnerControllersUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRunnerControllersUpdatePayloadBuilder state(final GitLabRunnerControllersUpdateState state) {
        this.state = state;
        return this;
    }

    public GitLabRunnerControllersUpdatePayload build() {
        return new GitLabRunnerControllersUpdatePayload(description, state);
    }
}
