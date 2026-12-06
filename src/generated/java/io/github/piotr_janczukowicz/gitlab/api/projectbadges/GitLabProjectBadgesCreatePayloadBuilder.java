package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBadgesCreatePayloadBuilder {

    private String linkUrl;
    private String imageUrl;
    private String name;

    private GitLabProjectBadgesCreatePayloadBuilder() {}

    public static GitLabProjectBadgesCreatePayloadBuilder builder() {
        return new GitLabProjectBadgesCreatePayloadBuilder();
    }

    public static GitLabProjectBadgesCreatePayloadBuilder builder(final GitLabProjectBadgesCreatePayload from) {
        return new GitLabProjectBadgesCreatePayloadBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .name(from.name());
    }

    public GitLabProjectBadgesCreatePayloadBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabProjectBadgesCreatePayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabProjectBadgesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectBadgesCreatePayload build() {
        return new GitLabProjectBadgesCreatePayload(linkUrl, imageUrl, name);
    }
}
