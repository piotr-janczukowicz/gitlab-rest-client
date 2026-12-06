package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLevelVariablesDeleteFilter(
        @JsonProperty("filter[environment_scope]") @Nullable String filterEnvironmentScope) {
    public static GitLabProjectLevelVariablesDeleteFilter empty() {
        return GitLabProjectLevelVariablesDeleteFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("filter[environment_scope]", filterEnvironmentScope)
                .build();
    }
}
