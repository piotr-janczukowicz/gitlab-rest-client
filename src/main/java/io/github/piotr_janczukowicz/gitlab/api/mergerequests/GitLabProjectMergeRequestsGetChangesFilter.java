package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabProjectMergeRequestsGetChangesFilter(
        @Nullable Boolean unidiff) {
    public static GitLabProjectMergeRequestsGetChangesFilter empty() {
        return GitLabProjectMergeRequestsGetChangesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("unidiff", unidiff).build();
    }
}
