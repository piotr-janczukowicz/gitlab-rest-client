package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabActiveContextUpdateCollectionPayload(
        @Nullable Integer queueShardCount,
        @Nullable Integer retryQueueShardCount,
        @Nullable Integer queueShardLimit,
        @Nullable Long connectionId) {
    public GitLabActiveContextUpdateCollectionPayload {
        if (queueShardCount == null && retryQueueShardCount == null && queueShardLimit == null) {
            throw new IllegalArgumentException(
                    "at least one of queueShardCount, retryQueueShardCount or queueShardLimit is required");
        }
        if (queueShardCount != null && retryQueueShardCount != null) {
            throw new IllegalArgumentException("queueShardCount and retryQueueShardCount must not both be given");
        }
    }
}
