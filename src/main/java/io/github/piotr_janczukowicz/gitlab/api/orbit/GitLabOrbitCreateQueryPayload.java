package io.github.piotr_janczukowicz.gitlab.api.orbit;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitCreateQueryPayload(
        @Nullable Map<String, Object> parameters,
        @Nullable GitLabOrbitCreateQueryResponseFormat responseFormat,
        @Nullable String sourceType) {
    public GitLabOrbitCreateQueryPayload {
        parameters = MapUtils.deepCopy(parameters);
    }
}
