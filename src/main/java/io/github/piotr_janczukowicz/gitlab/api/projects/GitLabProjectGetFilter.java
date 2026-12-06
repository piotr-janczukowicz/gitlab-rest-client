package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGetFilter(
        @Nullable Boolean statistics,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes,
        @Nullable Boolean license) {
    public GitLabProjectGetFilter {
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabProjectGetFilter empty() {
        return GitLabProjectGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("statistics", statistics)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .value("license", license)
                .build();
    }
}
