package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectImportExportRestoreGithubSyncPayloadBuilder {

    private String personalAccessToken;

    private GitLabProjectImportExportRestoreGithubSyncPayloadBuilder() {}

    public static GitLabProjectImportExportRestoreGithubSyncPayloadBuilder builder() {
        return new GitLabProjectImportExportRestoreGithubSyncPayloadBuilder();
    }

    public static GitLabProjectImportExportRestoreGithubSyncPayloadBuilder builder(final GitLabProjectImportExportRestoreGithubSyncPayload from) {
        return new GitLabProjectImportExportRestoreGithubSyncPayloadBuilder()
                .personalAccessToken(from.personalAccessToken());
    }

    public GitLabProjectImportExportRestoreGithubSyncPayloadBuilder personalAccessToken(final String personalAccessToken) {
        this.personalAccessToken = personalAccessToken;
        return this;
    }

    public GitLabProjectImportExportRestoreGithubSyncPayload build() {
        return new GitLabProjectImportExportRestoreGithubSyncPayload(personalAccessToken);
    }
}
