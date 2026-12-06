package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder {

    private String reason;

    private GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder() {}

    public static GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder builder() {
        return new GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder();
    }

    public static GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder builder(final GitLabNamespacesCreateStorageLimitExclusionPayload from) {
        return new GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder()
                .reason(from.reason());
    }

    public GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabNamespacesCreateStorageLimitExclusionPayload build() {
        return new GitLabNamespacesCreateStorageLimitExclusionPayload(reason);
    }
}
