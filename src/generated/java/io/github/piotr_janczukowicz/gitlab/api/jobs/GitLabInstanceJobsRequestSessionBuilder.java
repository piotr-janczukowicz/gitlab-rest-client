package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsRequestSessionBuilder {

    private String url;
    private String certificate;
    private String authorization;

    private GitLabInstanceJobsRequestSessionBuilder() {}

    public static GitLabInstanceJobsRequestSessionBuilder builder() {
        return new GitLabInstanceJobsRequestSessionBuilder();
    }

    public static GitLabInstanceJobsRequestSessionBuilder builder(final GitLabInstanceJobsRequestSession from) {
        return new GitLabInstanceJobsRequestSessionBuilder()
                .url(from.url())
                .certificate(from.certificate())
                .authorization(from.authorization());
    }

    public GitLabInstanceJobsRequestSessionBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabInstanceJobsRequestSessionBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitLabInstanceJobsRequestSessionBuilder authorization(final String authorization) {
        this.authorization = authorization;
        return this;
    }

    public GitLabInstanceJobsRequestSession build() {
        return new GitLabInstanceJobsRequestSession(url, certificate, authorization);
    }
}
