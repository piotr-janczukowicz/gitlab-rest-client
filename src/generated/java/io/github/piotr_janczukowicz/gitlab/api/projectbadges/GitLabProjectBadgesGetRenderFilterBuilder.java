package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBadgesGetRenderFilterBuilder {

    private String linkUrl;
    private String imageUrl;

    private GitLabProjectBadgesGetRenderFilterBuilder() {}

    public static GitLabProjectBadgesGetRenderFilterBuilder builder() {
        return new GitLabProjectBadgesGetRenderFilterBuilder();
    }

    public static GitLabProjectBadgesGetRenderFilterBuilder builder(final GitLabProjectBadgesGetRenderFilter from) {
        return new GitLabProjectBadgesGetRenderFilterBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl());
    }

    public GitLabProjectBadgesGetRenderFilterBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabProjectBadgesGetRenderFilterBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabProjectBadgesGetRenderFilter build() {
        return new GitLabProjectBadgesGetRenderFilter(linkUrl, imageUrl);
    }
}
