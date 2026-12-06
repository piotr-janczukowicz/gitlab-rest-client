package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowListRegisteredModels(
        @Nullable List<GitLabMlMlflowRegisteredModel> registeredModels,
        @Nullable String nextPageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code nextPageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabMlMlflowListRegisteredModels[registeredModels=" + registeredModels
                + ", nextPageToken=<redacted>]";
    }
}
