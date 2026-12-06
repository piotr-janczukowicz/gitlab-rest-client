package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabServiceAccountBuilder {

    private Long id;
    private String username;
    private String publicEmail;
    private String name;
    private String email;
    private String unconfirmedEmail;
    private Boolean external;

    private GitLabServiceAccountBuilder() {}

    public static GitLabServiceAccountBuilder builder() {
        return new GitLabServiceAccountBuilder();
    }

    public static GitLabServiceAccountBuilder builder(final GitLabServiceAccount from) {
        return new GitLabServiceAccountBuilder()
                .id(from.id())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .name(from.name())
                .email(from.email())
                .unconfirmedEmail(from.unconfirmedEmail())
                .external(from.external());
    }

    public GitLabServiceAccountBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabServiceAccountBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabServiceAccountBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabServiceAccountBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabServiceAccountBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabServiceAccountBuilder unconfirmedEmail(final String unconfirmedEmail) {
        this.unconfirmedEmail = unconfirmedEmail;
        return this;
    }

    public GitLabServiceAccountBuilder external(final Boolean external) {
        this.external = external;
        return this;
    }

    public GitLabServiceAccount build() {
        return new GitLabServiceAccount(id, username, publicEmail, name, email, unconfirmedEmail, external);
    }
}
