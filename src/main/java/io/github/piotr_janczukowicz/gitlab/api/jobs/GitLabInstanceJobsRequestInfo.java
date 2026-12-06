package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceJobsRequestInfo(
        @Nullable String name,
        @Nullable String version,
        @Nullable String revision,
        @Nullable String platform,
        @Nullable String architecture,
        @Nullable String executor,

        @Nullable Map<String, Object> features,
        @Nullable GitLabInstanceJobsRequestInfoConfig config,

        @Nullable Map<String, Object> labels) {
    public GitLabInstanceJobsRequestInfo {
        features = MapUtils.deepCopy(features);
        labels = MapUtils.deepCopy(labels);
    }
}
