package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder {

    private GitLabActiveContextUpdateCodeEnabledNamespaceId namespaceId;
    private GitLabActiveContextUpdateCodeEnabledNamespaceState state;
    private Long connectionId;

    private GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder() {}

    public static GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder builder() {
        return new GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder();
    }

    public static GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder builder(final GitLabActiveContextUpdateCodeEnabledNamespacePayload from) {
        return new GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder()
                .namespaceId(from.namespaceId())
                .state(from.state())
                .connectionId(from.connectionId());
    }

    public GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder namespaceId(final GitLabActiveContextUpdateCodeEnabledNamespaceId namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder state(final GitLabActiveContextUpdateCodeEnabledNamespaceState state) {
        this.state = state;
        return this;
    }

    public GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder connectionId(final Long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabActiveContextUpdateCodeEnabledNamespacePayload build() {
        return new GitLabActiveContextUpdateCodeEnabledNamespacePayload(namespaceId, state, connectionId);
    }
}
