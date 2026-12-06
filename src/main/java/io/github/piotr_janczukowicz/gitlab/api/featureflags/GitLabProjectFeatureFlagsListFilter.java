package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsListFilter(@Nullable GitLabProjectFeatureFlagsListScope scope) {
    public static GitLabProjectFeatureFlagsListFilter empty() {
        return GitLabProjectFeatureFlagsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectFeatureFlagsListScope::value)
                .build();
    }
}
