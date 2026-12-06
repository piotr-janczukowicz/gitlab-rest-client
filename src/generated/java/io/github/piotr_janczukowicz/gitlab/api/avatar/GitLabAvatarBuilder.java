package io.github.piotr_janczukowicz.gitlab.api.avatar;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAvatarBuilder {

    private String avatarUrl;

    private GitLabAvatarBuilder() {}

    public static GitLabAvatarBuilder builder() {
        return new GitLabAvatarBuilder();
    }

    public static GitLabAvatarBuilder builder(final GitLabAvatar from) {
        return new GitLabAvatarBuilder()
                .avatarUrl(from.avatarUrl());
    }

    public GitLabAvatarBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabAvatar build() {
        return new GitLabAvatar(avatarUrl);
    }
}
