package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAiActiveContextCodeEnabledNamespaceBuilder {

    private Long id;
    private Long namespaceId;
    private Long connectionId;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabAiActiveContextCodeEnabledNamespaceBuilder() {}

    public static GitLabAiActiveContextCodeEnabledNamespaceBuilder builder() {
        return new GitLabAiActiveContextCodeEnabledNamespaceBuilder();
    }

    public static GitLabAiActiveContextCodeEnabledNamespaceBuilder builder(final GitLabAiActiveContextCodeEnabledNamespace from) {
        return new GitLabAiActiveContextCodeEnabledNamespaceBuilder()
                .id(from.id())
                .namespaceId(from.namespaceId())
                .connectionId(from.connectionId())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder connectionId(final Long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespaceBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAiActiveContextCodeEnabledNamespace build() {
        return new GitLabAiActiveContextCodeEnabledNamespace(id, namespaceId, connectionId, state, createdAt, updatedAt);
    }
}
