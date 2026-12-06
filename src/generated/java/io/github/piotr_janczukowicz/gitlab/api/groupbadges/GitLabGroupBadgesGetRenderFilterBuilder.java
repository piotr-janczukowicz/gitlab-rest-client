package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBadgesGetRenderFilterBuilder {

    private String linkUrl;
    private String imageUrl;

    private GitLabGroupBadgesGetRenderFilterBuilder() {}

    public static GitLabGroupBadgesGetRenderFilterBuilder builder() {
        return new GitLabGroupBadgesGetRenderFilterBuilder();
    }

    public static GitLabGroupBadgesGetRenderFilterBuilder builder(final GitLabGroupBadgesGetRenderFilter from) {
        return new GitLabGroupBadgesGetRenderFilterBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl());
    }

    public GitLabGroupBadgesGetRenderFilterBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabGroupBadgesGetRenderFilterBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabGroupBadgesGetRenderFilter build() {
        return new GitLabGroupBadgesGetRenderFilter(linkUrl, imageUrl);
    }
}
