package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRelationsExportGetStatusFilter(
        @Nullable String relation) {
    public static GitLabProjectRelationsExportGetStatusFilter empty() {
        return GitLabProjectRelationsExportGetStatusFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("relation", relation).build();
    }
}
