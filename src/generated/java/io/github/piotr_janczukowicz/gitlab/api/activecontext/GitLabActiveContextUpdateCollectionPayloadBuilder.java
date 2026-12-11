package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextUpdateCollectionPayloadBuilder {

    private Integer queueShardCount;
    private Integer retryQueueShardCount;
    private Integer queueShardLimit;
    private Long connectionId;

    private GitLabActiveContextUpdateCollectionPayloadBuilder() {}

    public static GitLabActiveContextUpdateCollectionPayloadBuilder builder() {
        return new GitLabActiveContextUpdateCollectionPayloadBuilder();
    }

    public static GitLabActiveContextUpdateCollectionPayloadBuilder builder(final GitLabActiveContextUpdateCollectionPayload from) {
        return new GitLabActiveContextUpdateCollectionPayloadBuilder()
                .queueShardCount(from.queueShardCount())
                .retryQueueShardCount(from.retryQueueShardCount())
                .queueShardLimit(from.queueShardLimit())
                .connectionId(from.connectionId());
    }

    public GitLabActiveContextUpdateCollectionPayloadBuilder queueShardCount(final Integer queueShardCount) {
        this.queueShardCount = queueShardCount;
        return this;
    }

    public GitLabActiveContextUpdateCollectionPayloadBuilder retryQueueShardCount(final Integer retryQueueShardCount) {
        this.retryQueueShardCount = retryQueueShardCount;
        return this;
    }

    public GitLabActiveContextUpdateCollectionPayloadBuilder queueShardLimit(final Integer queueShardLimit) {
        this.queueShardLimit = queueShardLimit;
        return this;
    }

    public GitLabActiveContextUpdateCollectionPayloadBuilder connectionId(final Long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabActiveContextUpdateCollectionPayload build() {
        return new GitLabActiveContextUpdateCollectionPayload(queueShardCount, retryQueueShardCount, queueShardLimit, connectionId);
    }
}
