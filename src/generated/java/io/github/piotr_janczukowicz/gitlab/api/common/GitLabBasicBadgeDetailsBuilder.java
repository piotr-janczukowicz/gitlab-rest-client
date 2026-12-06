package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBasicBadgeDetailsBuilder {

    private String name;
    private String linkUrl;
    private String imageUrl;
    private String renderedLinkUrl;
    private String renderedImageUrl;

    private GitLabBasicBadgeDetailsBuilder() {}

    public static GitLabBasicBadgeDetailsBuilder builder() {
        return new GitLabBasicBadgeDetailsBuilder();
    }

    public static GitLabBasicBadgeDetailsBuilder builder(final GitLabBasicBadgeDetails from) {
        return new GitLabBasicBadgeDetailsBuilder()
                .name(from.name())
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .renderedLinkUrl(from.renderedLinkUrl())
                .renderedImageUrl(from.renderedImageUrl());
    }

    public GitLabBasicBadgeDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBasicBadgeDetailsBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabBasicBadgeDetailsBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabBasicBadgeDetailsBuilder renderedLinkUrl(final String renderedLinkUrl) {
        this.renderedLinkUrl = renderedLinkUrl;
        return this;
    }

    public GitLabBasicBadgeDetailsBuilder renderedImageUrl(final String renderedImageUrl) {
        this.renderedImageUrl = renderedImageUrl;
        return this;
    }

    public GitLabBasicBadgeDetails build() {
        return new GitLabBasicBadgeDetails(name, linkUrl, imageUrl, renderedLinkUrl, renderedImageUrl);
    }
}
