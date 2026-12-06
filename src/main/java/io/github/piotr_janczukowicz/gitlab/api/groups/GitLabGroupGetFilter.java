package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupGetFilter(
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes,
        @Nullable Boolean withProjects) {
    public GitLabGroupGetFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabGroupGetFilter empty() {
        return GitLabGroupGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .value("with_projects", withProjects)
                .build();
    }
}
