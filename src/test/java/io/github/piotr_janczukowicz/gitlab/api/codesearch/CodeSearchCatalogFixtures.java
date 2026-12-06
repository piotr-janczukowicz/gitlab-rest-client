package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.json.OptionalNull;

public final class CodeSearchCatalogFixtures {

    private CodeSearchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCodeSearchUpdateNamespacePayload codeSearchUpdateNamespacePayload() {
        return GitLabCodeSearchUpdateNamespacePayloadBuilder.builder()
                .numberOfReplicasOverride(OptionalNull.of(1))
                .build();
    }

    public static GitLabCodeSearchUpdateShardsIndexedNamespacePayload codeSearchUpdateShardsIndexedNamespacePayload() {
        return GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder.builder()
                .search(true)
                .build();
    }

    public static GitLabSearchZoektIndexedNamespace searchZoektIndexedNamespace() {
        return GitLabSearchZoektIndexedNamespaceBuilder.builder()
                .id(3_000_000_000L)
                .zoektShardId(3_000_000_000L)
                .zoektNodeId(3_000_000_000L)
                .namespaceId(3_000_000_000L)
                .numberOfReplicasOverride(1)
                .build();
    }

    public static GitLabSearchZoektNode searchZoektNode() {
        return GitLabSearchZoektNodeBuilder.builder()
                .id(3_000_000_000L)
                .indexBaseUrl("http://127.0.0.1:6060/")
                .searchBaseUrl("http://127.0.0.1:6070/")
                .build();
    }

    public static GitLabSearchZoektProjectIndexSuccess searchZoektProjectIndexSuccess() {
        return GitLabSearchZoektProjectIndexSuccessBuilder.builder()
                .jobId("job_id")
                .build();
    }
}
