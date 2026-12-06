package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfrombitbucketserver;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder {

    private String bitbucketServerUrl;
    private String bitbucketServerUsername;
    private String personalAccessToken;
    private String bitbucketServerProject;
    private String bitbucketServerRepo;
    private String newName;
    private String newNamespace;
    private GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy timeoutStrategy;

    private GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder() {}

    public static GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder builder() {
        return new GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder();
    }

    public static GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder builder(final GitLabImportRepositoryFromBitbucketServerCreatePayload from) {
        return new GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder()
                .bitbucketServerUrl(from.bitbucketServerUrl())
                .bitbucketServerUsername(from.bitbucketServerUsername())
                .personalAccessToken(from.personalAccessToken())
                .bitbucketServerProject(from.bitbucketServerProject())
                .bitbucketServerRepo(from.bitbucketServerRepo())
                .newName(from.newName())
                .newNamespace(from.newNamespace())
                .timeoutStrategy(from.timeoutStrategy());
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder bitbucketServerUrl(final String bitbucketServerUrl) {
        this.bitbucketServerUrl = bitbucketServerUrl;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder bitbucketServerUsername(final String bitbucketServerUsername) {
        this.bitbucketServerUsername = bitbucketServerUsername;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder personalAccessToken(final String personalAccessToken) {
        this.personalAccessToken = personalAccessToken;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder bitbucketServerProject(final String bitbucketServerProject) {
        this.bitbucketServerProject = bitbucketServerProject;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder bitbucketServerRepo(final String bitbucketServerRepo) {
        this.bitbucketServerRepo = bitbucketServerRepo;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder newNamespace(final String newNamespace) {
        this.newNamespace = newNamespace;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayloadBuilder timeoutStrategy(final GitLabImportRepositoryFromBitbucketServerCreateTimeoutStrategy timeoutStrategy) {
        this.timeoutStrategy = timeoutStrategy;
        return this;
    }

    public GitLabImportRepositoryFromBitbucketServerCreatePayload build() {
        return new GitLabImportRepositoryFromBitbucketServerCreatePayload(bitbucketServerUrl, bitbucketServerUsername, personalAccessToken, bitbucketServerProject, bitbucketServerRepo, newName, newNamespace, timeoutStrategy);
    }
}
