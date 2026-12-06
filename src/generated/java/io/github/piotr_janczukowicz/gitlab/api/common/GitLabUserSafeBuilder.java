package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserSafeBuilder {

    private Long id;
    private String username;
    private String publicEmail;
    private String name;

    private GitLabUserSafeBuilder() {}

    public static GitLabUserSafeBuilder builder() {
        return new GitLabUserSafeBuilder();
    }

    public static GitLabUserSafeBuilder builder(final GitLabUserSafe from) {
        return new GitLabUserSafeBuilder()
                .id(from.id())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .name(from.name());
    }

    public GitLabUserSafeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserSafeBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserSafeBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserSafeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserSafe build() {
        return new GitLabUserSafe(id, username, publicEmail, name);
    }
}
