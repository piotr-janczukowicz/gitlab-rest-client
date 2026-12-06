package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobRequestCredentialsBuilder {

    private String type;
    private String url;
    private String username;
    private String password;

    private GitLabCiJobRequestCredentialsBuilder() {}

    public static GitLabCiJobRequestCredentialsBuilder builder() {
        return new GitLabCiJobRequestCredentialsBuilder();
    }

    public static GitLabCiJobRequestCredentialsBuilder builder(final GitLabCiJobRequestCredentials from) {
        return new GitLabCiJobRequestCredentialsBuilder()
                .type(from.type())
                .url(from.url())
                .username(from.username())
                .password(from.password());
    }

    public GitLabCiJobRequestCredentialsBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabCiJobRequestCredentialsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabCiJobRequestCredentialsBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabCiJobRequestCredentialsBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabCiJobRequestCredentials build() {
        return new GitLabCiJobRequestCredentials(type, url, username, password);
    }
}
