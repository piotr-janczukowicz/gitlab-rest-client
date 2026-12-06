package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceDeployKeysListFilter(
        @JsonProperty("public") @Nullable Boolean isPublic) {
    public static GitLabInstanceDeployKeysListFilter empty() {
        return GitLabInstanceDeployKeysListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("public", isPublic).build();
    }
}
