package io.github.piotr_janczukowicz.gitlab.api.avatar;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAvatarGetFilterBuilder {

    private String email;
    private Long size;

    private GitLabAvatarGetFilterBuilder() {}

    public static GitLabAvatarGetFilterBuilder builder() {
        return new GitLabAvatarGetFilterBuilder();
    }

    public static GitLabAvatarGetFilterBuilder builder(final GitLabAvatarGetFilter from) {
        return new GitLabAvatarGetFilterBuilder()
                .email(from.email())
                .size(from.size());
    }

    public GitLabAvatarGetFilterBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabAvatarGetFilterBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabAvatarGetFilter build() {
        return new GitLabAvatarGetFilter(email, size);
    }
}
