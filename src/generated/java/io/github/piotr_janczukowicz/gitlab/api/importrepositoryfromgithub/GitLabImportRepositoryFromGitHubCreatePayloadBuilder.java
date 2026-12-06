package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabImportRepositoryFromGitHubCreatePayloadBuilder {

    private String personalAccessToken;
    private long repoId;
    private String newName;
    private String targetNamespace;
    private String githubHostname;
    private Map<String, Object> optionalStages;
    private GitLabImportRepositoryFromGitHubCreateTimeoutStrategy timeoutStrategy;
    private Integer paginationLimit;

    private GitLabImportRepositoryFromGitHubCreatePayloadBuilder() {}

    public static GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder() {
        return new GitLabImportRepositoryFromGitHubCreatePayloadBuilder();
    }

    public static GitLabImportRepositoryFromGitHubCreatePayloadBuilder builder(final GitLabImportRepositoryFromGitHubCreatePayload from) {
        return new GitLabImportRepositoryFromGitHubCreatePayloadBuilder()
                .personalAccessToken(from.personalAccessToken())
                .repoId(from.repoId())
                .newName(from.newName())
                .targetNamespace(from.targetNamespace())
                .githubHostname(from.githubHostname())
                .optionalStages(from.optionalStages())
                .timeoutStrategy(from.timeoutStrategy())
                .paginationLimit(from.paginationLimit());
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder personalAccessToken(final String personalAccessToken) {
        this.personalAccessToken = personalAccessToken;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder repoId(final long repoId) {
        this.repoId = repoId;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder targetNamespace(final String targetNamespace) {
        this.targetNamespace = targetNamespace;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder githubHostname(final String githubHostname) {
        this.githubHostname = githubHostname;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder optionalStages(final Map<String, Object> optionalStages) {
        this.optionalStages = optionalStages;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder timeoutStrategy(final GitLabImportRepositoryFromGitHubCreateTimeoutStrategy timeoutStrategy) {
        this.timeoutStrategy = timeoutStrategy;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayloadBuilder paginationLimit(final Integer paginationLimit) {
        this.paginationLimit = paginationLimit;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreatePayload build() {
        return new GitLabImportRepositoryFromGitHubCreatePayload(personalAccessToken, repoId, newName, targetNamespace, githubHostname, optionalStages, timeoutStrategy, paginationLimit);
    }
}
