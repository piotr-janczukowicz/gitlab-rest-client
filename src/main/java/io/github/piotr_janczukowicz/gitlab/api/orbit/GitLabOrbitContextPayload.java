package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitContextPayload(
        List<String> tokens,
        @Nullable Boolean expand,
        @Nullable GitLabOrbitContextResponseFormat responseFormat) {
    public GitLabOrbitContextPayload {
        tokens = ListUtils.copyOf(tokens, "tokens");
    }
}
