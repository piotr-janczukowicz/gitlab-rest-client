package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBadgesUpdatePayloadBuilder {

    private String linkUrl;
    private String imageUrl;
    private String name;

    private GitLabProjectBadgesUpdatePayloadBuilder() {}

    public static GitLabProjectBadgesUpdatePayloadBuilder builder() {
        return new GitLabProjectBadgesUpdatePayloadBuilder();
    }

    public static GitLabProjectBadgesUpdatePayloadBuilder builder(final GitLabProjectBadgesUpdatePayload from) {
        return new GitLabProjectBadgesUpdatePayloadBuilder()
                .linkUrl(from.linkUrl())
                .imageUrl(from.imageUrl())
                .name(from.name());
    }

    public GitLabProjectBadgesUpdatePayloadBuilder linkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }

    public GitLabProjectBadgesUpdatePayloadBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitLabProjectBadgesUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectBadgesUpdatePayload build() {
        return new GitLabProjectBadgesUpdatePayload(linkUrl, imageUrl, name);
    }
}
