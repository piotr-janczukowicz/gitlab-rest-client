package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBadgesCreatePayloadBuilder {

    private String linkUrl;
    private String imageUrl;
    private String name;

    private GitLabGroupBadgesCreatePayloadBuilder() {}

    public static GitLabGroupBadgesCreatePayloadBuilder builder() {
        return new GitLabGroupBadgesCreatePayloadBuilder();
    }

    public static GitLabGroupBadgesCreatePayloadBuilder builder(final GitLabGroupBadgesCreatePayload from) {
        return new GitLabGroupBadgesCreatePayloadBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .name(from.name());
    }

    public GitLabGroupBadgesCreatePayloadBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabGroupBadgesCreatePayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabGroupBadgesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupBadgesCreatePayload build() {
        return new GitLabGroupBadgesCreatePayload(linkUrl, imageUrl, name);
    }
}
