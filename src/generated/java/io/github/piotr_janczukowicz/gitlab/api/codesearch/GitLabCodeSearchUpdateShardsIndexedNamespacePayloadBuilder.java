package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder {

    private Boolean search;

    private GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder() {}

    public static GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder builder() {
        return new GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder();
    }

    public static GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder builder(final GitLabCodeSearchUpdateShardsIndexedNamespacePayload from) {
        return new GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder()
                .search(from.search());
    }

    public GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder search(final Boolean search) {
        this.search = search;
        return this;
    }

    public GitLabCodeSearchUpdateShardsIndexedNamespacePayload build() {
        return new GitLabCodeSearchUpdateShardsIndexedNamespacePayload(search);
    }
}
