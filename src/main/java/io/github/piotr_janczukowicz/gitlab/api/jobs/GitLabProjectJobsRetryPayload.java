package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsRetryPayload(@Nullable Map<String, Object> inputs) {
    public GitLabProjectJobsRetryPayload {
        inputs = MapUtils.deepCopy(inputs);
    }
}
