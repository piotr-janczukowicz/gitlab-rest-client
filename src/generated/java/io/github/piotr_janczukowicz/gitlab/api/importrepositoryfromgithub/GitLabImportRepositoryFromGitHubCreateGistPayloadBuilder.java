package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder {

    private String personalAccessToken;

    private GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder() {}

    public static GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder builder() {
        return new GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder();
    }

    public static GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder builder(final GitLabImportRepositoryFromGitHubCreateGistPayload from) {
        return new GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder()
                .personalAccessToken(from.personalAccessToken());
    }

    public GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder personalAccessToken(final String personalAccessToken) {
        this.personalAccessToken = personalAccessToken;
        return this;
    }

    public GitLabImportRepositoryFromGitHubCreateGistPayload build() {
        return new GitLabImportRepositoryFromGitHubCreateGistPayload(personalAccessToken);
    }
}
