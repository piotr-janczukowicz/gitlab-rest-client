package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSearchZoektNodeBuilder {

    private Long id;
    private String indexBaseUrl;
    private String searchBaseUrl;

    private GitLabSearchZoektNodeBuilder() {}

    public static GitLabSearchZoektNodeBuilder builder() {
        return new GitLabSearchZoektNodeBuilder();
    }

    public static GitLabSearchZoektNodeBuilder builder(final GitLabSearchZoektNode from) {
        return new GitLabSearchZoektNodeBuilder()
                .id(from.id())
                .indexBaseUrl(from.indexBaseUrl())
                .searchBaseUrl(from.searchBaseUrl());
    }

    public GitLabSearchZoektNodeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSearchZoektNodeBuilder indexBaseUrl(final String indexBaseUrl) {
        this.indexBaseUrl = indexBaseUrl;
        return this;
    }

    public GitLabSearchZoektNodeBuilder searchBaseUrl(final String searchBaseUrl) {
        this.searchBaseUrl = searchBaseUrl;
        return this;
    }

    public GitLabSearchZoektNode build() {
        return new GitLabSearchZoektNode(id, indexBaseUrl, searchBaseUrl);
    }
}
