package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceStorageLimitExclusionBuilder {

    private Long id;
    private Long namespaceId;
    private String namespaceName;
    private String reason;

    private GitLabNamespaceStorageLimitExclusionBuilder() {}

    public static GitLabNamespaceStorageLimitExclusionBuilder builder() {
        return new GitLabNamespaceStorageLimitExclusionBuilder();
    }

    public static GitLabNamespaceStorageLimitExclusionBuilder builder(final GitLabNamespaceStorageLimitExclusion from) {
        return new GitLabNamespaceStorageLimitExclusionBuilder()
                .id(from.id())
                .namespaceId(from.namespaceId())
                .namespaceName(from.namespaceName())
                .reason(from.reason());
    }

    public GitLabNamespaceStorageLimitExclusionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceStorageLimitExclusionBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabNamespaceStorageLimitExclusionBuilder namespaceName(final String namespaceName) {
        this.namespaceName = namespaceName;
        return this;
    }

    public GitLabNamespaceStorageLimitExclusionBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabNamespaceStorageLimitExclusion build() {
        return new GitLabNamespaceStorageLimitExclusion(id, namespaceId, namespaceName, reason);
    }
}
