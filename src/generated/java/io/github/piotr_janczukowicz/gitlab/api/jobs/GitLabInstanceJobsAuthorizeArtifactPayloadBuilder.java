package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsAuthorizeArtifactPayloadBuilder {

    private String token;
    private Integer filesize;
    private GitLabInstanceJobsAuthorizeArtifactType artifactType;

    private GitLabInstanceJobsAuthorizeArtifactPayloadBuilder() {}

    public static GitLabInstanceJobsAuthorizeArtifactPayloadBuilder builder() {
        return new GitLabInstanceJobsAuthorizeArtifactPayloadBuilder();
    }

    public static GitLabInstanceJobsAuthorizeArtifactPayloadBuilder builder(final GitLabInstanceJobsAuthorizeArtifactPayload from) {
        return new GitLabInstanceJobsAuthorizeArtifactPayloadBuilder()
                .token(from.token())
                .filesize(from.filesize())
                .artifactType(from.artifactType());
    }

    public GitLabInstanceJobsAuthorizeArtifactPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceJobsAuthorizeArtifactPayloadBuilder filesize(final Integer filesize) {
        this.filesize = filesize;
        return this;
    }

    public GitLabInstanceJobsAuthorizeArtifactPayloadBuilder artifactType(final GitLabInstanceJobsAuthorizeArtifactType artifactType) {
        this.artifactType = artifactType;
        return this;
    }

    public GitLabInstanceJobsAuthorizeArtifactPayload build() {
        return new GitLabInstanceJobsAuthorizeArtifactPayload(token, filesize, artifactType);
    }
}
