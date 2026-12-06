package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSearchZoektIndexedNamespaceBuilder {

    private Long id;
    private Long zoektShardId;
    private Long zoektNodeId;
    private Long namespaceId;
    private Integer numberOfReplicasOverride;

    private GitLabSearchZoektIndexedNamespaceBuilder() {}

    public static GitLabSearchZoektIndexedNamespaceBuilder builder() {
        return new GitLabSearchZoektIndexedNamespaceBuilder();
    }

    public static GitLabSearchZoektIndexedNamespaceBuilder builder(final GitLabSearchZoektIndexedNamespace from) {
        return new GitLabSearchZoektIndexedNamespaceBuilder()
                .id(from.id())
                .zoektShardId(from.zoektShardId())
                .zoektNodeId(from.zoektNodeId())
                .namespaceId(from.namespaceId())
                .numberOfReplicasOverride(from.numberOfReplicasOverride());
    }

    public GitLabSearchZoektIndexedNamespaceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSearchZoektIndexedNamespaceBuilder zoektShardId(final Long zoektShardId) {
        this.zoektShardId = zoektShardId;
        return this;
    }

    public GitLabSearchZoektIndexedNamespaceBuilder zoektNodeId(final Long zoektNodeId) {
        this.zoektNodeId = zoektNodeId;
        return this;
    }

    public GitLabSearchZoektIndexedNamespaceBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabSearchZoektIndexedNamespaceBuilder numberOfReplicasOverride(final Integer numberOfReplicasOverride) {
        this.numberOfReplicasOverride = numberOfReplicasOverride;
        return this;
    }

    public GitLabSearchZoektIndexedNamespace build() {
        return new GitLabSearchZoektIndexedNamespace(id, zoektShardId, zoektNodeId, namespaceId, numberOfReplicasOverride);
    }
}
