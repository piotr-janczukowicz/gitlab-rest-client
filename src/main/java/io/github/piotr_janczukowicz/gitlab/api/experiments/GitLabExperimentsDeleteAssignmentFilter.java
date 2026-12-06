package io.github.piotr_janczukowicz.gitlab.api.experiments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabExperimentsDeleteAssignmentFilter(
        @Nullable Map<String, Object> context) {
    public GitLabExperimentsDeleteAssignmentFilter {
        context = MapUtils.deepCopy(context);
    }

    public static GitLabExperimentsDeleteAssignmentFilter empty() {
        return GitLabExperimentsDeleteAssignmentFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().map("context", context).build();
    }
}
