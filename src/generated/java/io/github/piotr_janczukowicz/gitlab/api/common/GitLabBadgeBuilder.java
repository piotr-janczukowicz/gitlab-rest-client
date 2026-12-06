package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBadgeBuilder {

    private String name;
    private String linkUrl;
    private String imageUrl;
    private String renderedLinkUrl;
    private String renderedImageUrl;
    private Long id;
    private String kind;

    private GitLabBadgeBuilder() {}

    public static GitLabBadgeBuilder builder() {
        return new GitLabBadgeBuilder();
    }

    public static GitLabBadgeBuilder builder(final GitLabBadge from) {
        return new GitLabBadgeBuilder()
                .name(from.name())
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .renderedLinkUrl(from.renderedLinkUrl())
                .renderedImageUrl(from.renderedImageUrl())
                .id(from.id())
                .kind(from.kind());
    }

    public GitLabBadgeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBadgeBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabBadgeBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabBadgeBuilder renderedLinkUrl(final String renderedLinkUrl) {
        this.renderedLinkUrl = renderedLinkUrl;
        return this;
    }

    public GitLabBadgeBuilder renderedImageUrl(final String renderedImageUrl) {
        this.renderedImageUrl = renderedImageUrl;
        return this;
    }

    public GitLabBadgeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBadgeBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitLabBadge build() {
        return new GitLabBadge(name, linkUrl, imageUrl, renderedLinkUrl, renderedImageUrl, id, kind);
    }
}
