package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsUpdateStrategy(
        @Nullable Long id,
        @Nullable String name,

        @Nullable Map<String, Object> parameters,
        @Nullable Long userListId,
        @JsonProperty("_destroy") @Nullable Boolean destroy,
        @Nullable List<GitLabProjectFeatureFlagsUpdateStrategyScope> scopes) {
    public GitLabProjectFeatureFlagsUpdateStrategy {
        parameters = MapUtils.deepCopy(parameters);
        scopes = ListUtils.copy(scopes);
    }
}
