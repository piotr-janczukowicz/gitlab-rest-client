package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagsCreateStrategy(
        String name,

        @Nullable Map<String, Object> parameters,
        @Nullable Long userListId,
        @Nullable List<GitLabProjectFeatureFlagsCreateStrategyScope> scopes) {
    public GitLabProjectFeatureFlagsCreateStrategy {
        requireNonNull(name, "name");
        parameters = MapUtils.deepCopy(parameters);
        scopes = ListUtils.copy(scopes);
    }
}
