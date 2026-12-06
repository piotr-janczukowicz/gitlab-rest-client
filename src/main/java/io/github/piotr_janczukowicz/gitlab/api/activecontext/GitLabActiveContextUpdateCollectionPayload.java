package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabActiveContextUpdateCollectionPayload(
        @Nullable Integer queueShardCount,
        @Nullable Integer queueShardLimit,
        @Nullable Long connectionId) {
    public GitLabActiveContextUpdateCollectionPayload {
        if (queueShardCount == null && queueShardLimit == null) {
            throw new IllegalArgumentException("at least one of queueShardCount or queueShardLimit is required");
        }
    }
}
