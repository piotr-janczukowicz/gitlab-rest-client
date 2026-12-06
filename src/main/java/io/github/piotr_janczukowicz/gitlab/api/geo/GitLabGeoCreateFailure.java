package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoCreateFailure(
        String errorType,
        String replicableName,
        long replicableId,
        int verificationRetryCount,

        @Nullable Map<String, Object> context) {
    public GitLabGeoCreateFailure {
        requireNonNull(errorType, "errorType");
        requireNonNull(replicableName, "replicableName");
        context = MapUtils.deepCopy(context);
    }
}
