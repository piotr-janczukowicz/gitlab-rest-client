package io.github.piotr_janczukowicz.gitlab.api.projectimport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectImportCreatePayloadBuilder {

    private String bitbucketEmail;
    private String bitbucketApiToken;
    private String repoPath;
    private String targetNamespace;
    private String newName;

    private GitLabProjectImportCreatePayloadBuilder() {}

    public static GitLabProjectImportCreatePayloadBuilder builder() {
        return new GitLabProjectImportCreatePayloadBuilder();
    }

    public static GitLabProjectImportCreatePayloadBuilder builder(final GitLabProjectImportCreatePayload from) {
        return new GitLabProjectImportCreatePayloadBuilder()
                .bitbucketEmail(from.bitbucketEmail())
                .bitbucketApiToken(from.bitbucketApiToken())
                .repoPath(from.repoPath())
                .targetNamespace(from.targetNamespace())
                .newName(from.newName());
    }

    public GitLabProjectImportCreatePayloadBuilder bitbucketEmail(final String bitbucketEmail) {
        this.bitbucketEmail = bitbucketEmail;
        return this;
    }

    public GitLabProjectImportCreatePayloadBuilder bitbucketApiToken(final String bitbucketApiToken) {
        this.bitbucketApiToken = bitbucketApiToken;
        return this;
    }

    public GitLabProjectImportCreatePayloadBuilder repoPath(final String repoPath) {
        this.repoPath = repoPath;
        return this;
    }

    public GitLabProjectImportCreatePayloadBuilder targetNamespace(final String targetNamespace) {
        this.targetNamespace = targetNamespace;
        return this;
    }

    public GitLabProjectImportCreatePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabProjectImportCreatePayload build() {
        return new GitLabProjectImportCreatePayload(bitbucketEmail, bitbucketApiToken, repoPath, targetNamespace, newName);
    }
}
