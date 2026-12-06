package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextReplayDeadQueuePayloadBuilder {

    private String queue;

    private GitLabActiveContextReplayDeadQueuePayloadBuilder() {}

    public static GitLabActiveContextReplayDeadQueuePayloadBuilder builder() {
        return new GitLabActiveContextReplayDeadQueuePayloadBuilder();
    }

    public static GitLabActiveContextReplayDeadQueuePayloadBuilder builder(final GitLabActiveContextReplayDeadQueuePayload from) {
        return new GitLabActiveContextReplayDeadQueuePayloadBuilder()
                .queue(from.queue());
    }

    public GitLabActiveContextReplayDeadQueuePayloadBuilder queue(final String queue) {
        this.queue = queue;
        return this;
    }

    public GitLabActiveContextReplayDeadQueuePayload build() {
        return new GitLabActiveContextReplayDeadQueuePayload(queue);
    }
}
