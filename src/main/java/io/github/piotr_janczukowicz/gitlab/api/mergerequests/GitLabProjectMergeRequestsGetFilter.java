package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestsGetFilter(
        @Nullable Boolean renderHtml,
        @Nullable Boolean includeDivergedCommitsCount,
        @Nullable Boolean includeRebaseInProgress) {
    public static GitLabProjectMergeRequestsGetFilter empty() {
        return GitLabProjectMergeRequestsGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("render_html", renderHtml)
                .value("include_diverged_commits_count", includeDivergedCommitsCount)
                .value("include_rebase_in_progress", includeRebaseInProgress)
                .build();
    }
}
