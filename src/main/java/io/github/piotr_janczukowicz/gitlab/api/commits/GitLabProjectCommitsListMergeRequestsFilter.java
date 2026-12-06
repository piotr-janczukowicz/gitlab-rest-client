package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsListMergeRequestsFilter(
        @Nullable String state) {
    public static GitLabProjectCommitsListMergeRequestsFilter empty() {
        return GitLabProjectCommitsListMergeRequestsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("state", state).build();
    }
}
