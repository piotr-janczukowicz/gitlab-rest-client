package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseLinkBuilder {

    private Long id;
    private String name;
    private String url;
    private String directAssetUrl;
    private GitLabReleaseLinkType linkType;

    private GitLabReleaseLinkBuilder() {}

    public static GitLabReleaseLinkBuilder builder() {
        return new GitLabReleaseLinkBuilder();
    }

    public static GitLabReleaseLinkBuilder builder(final GitLabReleaseLink from) {
        return new GitLabReleaseLinkBuilder()
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .directAssetUrl(from.directAssetUrl())
                .linkType(from.linkType());
    }

    public GitLabReleaseLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabReleaseLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseLinkBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabReleaseLinkBuilder directAssetUrl(final String directAssetUrl) {
        this.directAssetUrl = directAssetUrl;
        return this;
    }

    public GitLabReleaseLinkBuilder linkType(final GitLabReleaseLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabReleaseLink build() {
        return new GitLabReleaseLink(id, name, url, directAssetUrl, linkType);
    }
}
