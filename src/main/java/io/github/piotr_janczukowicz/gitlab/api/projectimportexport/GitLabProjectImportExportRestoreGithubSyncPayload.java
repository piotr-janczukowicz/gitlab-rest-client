package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportExportRestoreGithubSyncPayload(String personalAccessToken) {
    public GitLabProjectImportExportRestoreGithubSyncPayload {
        requireNonNull(personalAccessToken, "personalAccessToken");
        requireMinLength(personalAccessToken, 1, "personalAccessToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code personalAccessToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectImportExportRestoreGithubSyncPayload[personalAccessToken=<redacted>]";
    }
}
