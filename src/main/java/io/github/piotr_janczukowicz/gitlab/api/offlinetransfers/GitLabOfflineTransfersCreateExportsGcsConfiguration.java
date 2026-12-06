package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateExportsGcsConfiguration(String googleProject, String googleJsonKeyString) {
    public GitLabOfflineTransfersCreateExportsGcsConfiguration {
        requireNonNull(googleProject, "googleProject");
        requireNonNull(googleJsonKeyString, "googleJsonKeyString");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code googleJsonKeyString} redacted
     */
    @Override
    public String toString() {
        return "GitLabOfflineTransfersCreateExportsGcsConfiguration[googleProject=" + googleProject
                + ", googleJsonKeyString=<redacted>]";
    }
}
