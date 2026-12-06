package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSearchMlMlflowApiMlflowExperimentPayload(
        @Nullable Integer maxResults,
        @Nullable GitLabProjectSearchMlMlflowApiMlflowExperimentOrderBy orderBy,
        @Nullable String pageToken,
        @Nullable String filter) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectSearchMlMlflowApiMlflowExperimentPayload[maxResults=" + maxResults + ", orderBy=" + orderBy
                + ", pageToken=<redacted>, filter=" + filter + "]";
    }
}
