package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextReplayDeadQueuePayloadBuilder {

    private GitLabActiveContextReplayDeadQueueSourceQueue sourceQueue;
    private String targetQueue;

    private GitLabActiveContextReplayDeadQueuePayloadBuilder() {}

    public static GitLabActiveContextReplayDeadQueuePayloadBuilder builder() {
        return new GitLabActiveContextReplayDeadQueuePayloadBuilder();
    }

    public static GitLabActiveContextReplayDeadQueuePayloadBuilder builder(final GitLabActiveContextReplayDeadQueuePayload from) {
        return new GitLabActiveContextReplayDeadQueuePayloadBuilder()
                .sourceQueue(from.sourceQueue())
                .targetQueue(from.targetQueue());
    }

    public GitLabActiveContextReplayDeadQueuePayloadBuilder sourceQueue(final GitLabActiveContextReplayDeadQueueSourceQueue sourceQueue) {
        this.sourceQueue = sourceQueue;
        return this;
    }

    public GitLabActiveContextReplayDeadQueuePayloadBuilder targetQueue(final String targetQueue) {
        this.targetQueue = targetQueue;
        return this;
    }

    public GitLabActiveContextReplayDeadQueuePayload build() {
        return new GitLabActiveContextReplayDeadQueuePayload(sourceQueue, targetQueue);
    }
}
