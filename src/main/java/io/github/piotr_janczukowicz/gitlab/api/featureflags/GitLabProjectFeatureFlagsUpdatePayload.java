package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsUpdatePayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean active,
        @Nullable List<GitLabProjectFeatureFlagsUpdateStrategy> strategies) {
    public GitLabProjectFeatureFlagsUpdatePayload {
        strategies = ListUtils.copy(strategies);
    }
}
