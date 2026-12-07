package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import java.time.Instant;
import java.util.Map;

public final class ActiveContextCatalogFixtures {

    private ActiveContextCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabActiveContextActivateConnectionPayload activeContextActivateConnectionPayload() {
        return GitLabActiveContextActivateConnectionPayloadBuilder.builder()
                .connectionId(3_000_000_000L)
                .build();
    }

    public static GitLabActiveContextDeactivateConnectionPayload activeContextDeactivateConnectionPayload() {
        return GitLabActiveContextDeactivateConnectionPayloadBuilder.builder()
                .connectionId(3_000_000_000L)
                .build();
    }

    public static GitLabActiveContextReplayDeadQueuePayload activeContextReplayDeadQueuePayload() {
        return GitLabActiveContextReplayDeadQueuePayloadBuilder.builder()
                .sourceQueue(GitLabActiveContextReplayDeadQueueSourceQueue.DEAD_QUEUE)
                .targetQueue("target_queue")
                .build();
    }

    public static GitLabActiveContextUpdateCodeEnabledNamespacePayload
            activeContextUpdateCodeEnabledNamespacePayload() {
        return GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder.builder()
                .namespaceId(GitLabActiveContextUpdateCodeEnabledNamespaceId.of("text"))
                .state(GitLabActiveContextUpdateCodeEnabledNamespaceState.PENDING)
                .connectionId(3_000_000_000L)
                .build();
    }

    public static GitLabActiveContextUpdateCollectionPayload activeContextUpdateCollectionPayload() {
        return GitLabActiveContextUpdateCollectionPayloadBuilder.builder()
                .queueShardCount(1)
                .connectionId(3_000_000_000L)
                .build();
    }

    public static GitLabAiActiveContextCodeEnabledNamespace aiActiveContextCodeEnabledNamespace() {
        return GitLabAiActiveContextCodeEnabledNamespaceBuilder.builder()
                .id(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .connectionId(3_000_000_000L)
                .state("pending")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAiActiveContextCollection aiActiveContextCollection() {
        return GitLabAiActiveContextCollectionBuilder.builder()
                .id(3_000_000_000L)
                .name("gitlab_active_context_code")
                .connectionId(3_000_000_000L)
                .options(Map.of("key", "value"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabAiActiveContextConnection aiActiveContextConnection() {
        return GitLabAiActiveContextConnectionBuilder.builder()
                .id(3_000_000_000L)
                .name("elastic")
                .adapterClass("ActiveContext::Databases::Elasticsearch::Adapter")
                .prefix("gitlab")
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
