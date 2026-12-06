package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBadgesUpdatePayloadBuilder {

    private String linkUrl;
    private String imageUrl;
    private String name;

    private GitLabGroupBadgesUpdatePayloadBuilder() {}

    public static GitLabGroupBadgesUpdatePayloadBuilder builder() {
        return new GitLabGroupBadgesUpdatePayloadBuilder();
    }

    public static GitLabGroupBadgesUpdatePayloadBuilder builder(final GitLabGroupBadgesUpdatePayload from) {
        return new GitLabGroupBadgesUpdatePayloadBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .name(from.name());
    }

    public GitLabGroupBadgesUpdatePayloadBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabGroupBadgesUpdatePayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabGroupBadgesUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupBadgesUpdatePayload build() {
        return new GitLabGroupBadgesUpdatePayload(linkUrl, imageUrl, name);
    }
}
