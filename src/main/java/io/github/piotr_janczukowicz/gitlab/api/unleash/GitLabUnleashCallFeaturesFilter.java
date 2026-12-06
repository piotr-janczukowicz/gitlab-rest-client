package io.github.piotr_janczukowicz.gitlab.api.unleash;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabUnleashCallFeaturesFilter(
        @Nullable String instanceId, @Nullable String appName) {
    public static GitLabUnleashCallFeaturesFilter empty() {
        return GitLabUnleashCallFeaturesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("instance_id", instanceId)
                .text("app_name", appName)
                .build();
    }
}
