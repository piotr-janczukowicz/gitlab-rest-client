package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImportRepositoryFromGitHubCreateGistPayload(String personalAccessToken) {
    public GitLabImportRepositoryFromGitHubCreateGistPayload {
        requireNonNull(personalAccessToken, "personalAccessToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code personalAccessToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabImportRepositoryFromGitHubCreateGistPayload[personalAccessToken=<redacted>]";
    }
}
