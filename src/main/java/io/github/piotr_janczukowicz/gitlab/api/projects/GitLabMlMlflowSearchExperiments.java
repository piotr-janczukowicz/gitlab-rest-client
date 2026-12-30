package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowSearchExperiments(
        @Nullable List<GitLabMlMlflowExperiment> experiments,
        @Nullable String nextPageToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code nextPageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabMlMlflowSearchExperiments[experiments=" + experiments + ", nextPageToken=<redacted>]";
    }
}
