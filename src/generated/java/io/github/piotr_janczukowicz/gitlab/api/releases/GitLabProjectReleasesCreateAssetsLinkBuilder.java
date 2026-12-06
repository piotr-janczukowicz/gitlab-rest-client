package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;

@Generated
public final class GitLabProjectReleasesCreateAssetsLinkBuilder {

    private String name;
    private String url;
    private String directAssetPath;
    private String filepath;
    private GitLabReleaseLinkType linkType;

    private GitLabProjectReleasesCreateAssetsLinkBuilder() {}

    public static GitLabProjectReleasesCreateAssetsLinkBuilder builder() {
        return new GitLabProjectReleasesCreateAssetsLinkBuilder();
    }

    public static GitLabProjectReleasesCreateAssetsLinkBuilder builder(final GitLabProjectReleasesCreateAssetsLink from) {
        return new GitLabProjectReleasesCreateAssetsLinkBuilder()
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .filepath(from.filepath())
                .linkType(from.linkType());
    }

    public GitLabProjectReleasesCreateAssetsLinkBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectReleasesCreateAssetsLinkBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectReleasesCreateAssetsLinkBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabProjectReleasesCreateAssetsLinkBuilder filepath(final String filepath) {
        this.filepath = filepath;
        return this;
    }

    public GitLabProjectReleasesCreateAssetsLinkBuilder linkType(final GitLabReleaseLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectReleasesCreateAssetsLink build() {
        return new GitLabProjectReleasesCreateAssetsLink(name, url, directAssetPath, filepath, linkType);
    }
}
