package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowModelVersion(
        @Nullable String name,
        @Nullable String version,
        @Nullable Long creationTimestamp,
        @Nullable Long lastUpdatedTimestamp,
        @Nullable String userId,
        @Nullable String currentStage,
        @Nullable String description,
        @Nullable String source,
        @Nullable String runId,
        @Nullable String status,
        @Nullable String statusMessage,
        @Nullable List<GitLabMlMlflowKeyValue> tags,
        @Nullable String runLink,
        @Nullable List<String> aliases) {}
