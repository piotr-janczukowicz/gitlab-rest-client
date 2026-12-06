package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectHousekeepingPayloadBuilder {

    private GitLabProjectHousekeepingTask task;

    private GitLabProjectHousekeepingPayloadBuilder() {}

    public static GitLabProjectHousekeepingPayloadBuilder builder() {
        return new GitLabProjectHousekeepingPayloadBuilder();
    }

    public static GitLabProjectHousekeepingPayloadBuilder builder(final GitLabProjectHousekeepingPayload from) {
        return new GitLabProjectHousekeepingPayloadBuilder()
                .task(from.task());
    }

    public GitLabProjectHousekeepingPayloadBuilder task(final GitLabProjectHousekeepingTask task) {
        this.task = task;
        return this;
    }

    public GitLabProjectHousekeepingPayload build() {
        return new GitLabProjectHousekeepingPayload(task);
    }
}
