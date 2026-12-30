package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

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
        requireMaxLength(version, 2048, "version");
        requireMaxLength(revision, 255, "revision");
        requireMaxLength(platform, 255, "platform");
        requireMaxLength(architecture, 255, "architecture");
        features = MapUtils.deepCopy(features);
        labels = MapUtils.deepCopy(labels);
    }
}
