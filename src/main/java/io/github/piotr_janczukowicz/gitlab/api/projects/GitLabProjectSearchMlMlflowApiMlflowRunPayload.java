package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSearchMlMlflowApiMlflowRunPayload(
        List<String> experimentIds,
        @Nullable Integer maxResults,
        @Nullable GitLabProjectSearchMlMlflowApiMlflowRunOrderBy orderBy,
        @Nullable String pageToken) {
    public GitLabProjectSearchMlMlflowApiMlflowRunPayload {
        experimentIds = ListUtils.copyOf(experimentIds, "experimentIds");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code pageToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectSearchMlMlflowApiMlflowRunPayload[experimentIds=" + experimentIds + ", maxResults="
                + maxResults + ", orderBy=" + orderBy + ", pageToken=<redacted>]";
    }
}
