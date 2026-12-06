package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectImportExportGitPayloadBuilder {

    private String importUrl;
    private String importUrlUser;
    private String importUrlPassword;

    private GitLabProjectImportExportGitPayloadBuilder() {}

    public static GitLabProjectImportExportGitPayloadBuilder builder() {
        return new GitLabProjectImportExportGitPayloadBuilder();
    }

    public static GitLabProjectImportExportGitPayloadBuilder builder(final GitLabProjectImportExportGitPayload from) {
        return new GitLabProjectImportExportGitPayloadBuilder()
                .importUrl(from.importUrl())
                .importUrlUser(from.importUrlUser())
                .importUrlPassword(from.importUrlPassword());
    }

    public GitLabProjectImportExportGitPayloadBuilder importUrl(final String importUrl) {
        this.importUrl = importUrl;
        return this;
    }

    public GitLabProjectImportExportGitPayloadBuilder importUrlUser(final String importUrlUser) {
        this.importUrlUser = importUrlUser;
        return this;
    }

    public GitLabProjectImportExportGitPayloadBuilder importUrlPassword(final String importUrlPassword) {
        this.importUrlPassword = importUrlPassword;
        return this;
    }

    public GitLabProjectImportExportGitPayload build() {
        return new GitLabProjectImportExportGitPayload(importUrl, importUrlUser, importUrlPassword);
    }
}
