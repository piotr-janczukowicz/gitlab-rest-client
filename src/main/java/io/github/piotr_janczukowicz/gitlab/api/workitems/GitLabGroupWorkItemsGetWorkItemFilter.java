package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsGetWorkItemFilter(
        @Nullable String fields, @Nullable String features) {
    public static GitLabGroupWorkItemsGetWorkItemFilter empty() {
        return GitLabGroupWorkItemsGetWorkItemFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("fields", fields)
                .text("features", features)
                .build();
    }
}
