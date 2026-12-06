package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabServiceDataTrackEventPayload(
        String event,
        @Nullable Long namespaceId,
        @Nullable Long projectId,
        @Nullable String projectPath,

        @Nullable Map<String, Object> additionalProperties,
        @Nullable Boolean sendToSnowplow) {
    public GitLabServiceDataTrackEventPayload {
        requireNonNull(event, "event");
        additionalProperties = MapUtils.deepCopy(additionalProperties);
        if (projectId != null && projectPath != null) {
            throw new IllegalArgumentException("projectId and projectPath must not both be given");
        }
    }
}
