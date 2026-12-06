package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTransferPayloadBuilder {

    private String namespace;

    private GitLabProjectTransferPayloadBuilder() {}

    public static GitLabProjectTransferPayloadBuilder builder() {
        return new GitLabProjectTransferPayloadBuilder();
    }

    public static GitLabProjectTransferPayloadBuilder builder(final GitLabProjectTransferPayload from) {
        return new GitLabProjectTransferPayloadBuilder()
                .namespace(from.namespace());
    }

    public GitLabProjectTransferPayloadBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectTransferPayload build() {
        return new GitLabProjectTransferPayload(namespace);
    }
}
