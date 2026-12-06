package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectImportExportGitPayload(
        String importUrl,
        @Nullable String importUrlUser,
        @Nullable String importUrlPassword) {
    public GitLabProjectImportExportGitPayload {
        requireNonNull(importUrl, "importUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code importUrlPassword} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectImportExportGitPayload[importUrl=" + importUrl + ", importUrlUser=" + importUrlUser
                + ", importUrlPassword=<redacted>]";
    }
}
