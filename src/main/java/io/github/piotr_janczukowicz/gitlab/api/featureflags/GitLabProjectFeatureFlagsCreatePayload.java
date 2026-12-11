package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsCreatePayload(
        String name,
        @Nullable String description,
        @Nullable Boolean active,
        @Nullable String version,
        @Nullable List<GitLabProjectFeatureFlagsCreateStrategy> strategies) {
    public GitLabProjectFeatureFlagsCreatePayload {
        requireNonNull(name, "name");
        strategies = ListUtils.copy(strategies);
    }
}
