package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowRegisteredModel(
        @Nullable String name,
        @Nullable Long creationTimestamp,
        @Nullable Long lastUpdatedTimestamp,
        @Nullable String description,
        @Nullable String userId,
        @Nullable List<GitLabMlMlflowKeyValue> tags,
        @Nullable List<GitLabMlMlflowModelVersion> latestVersions) {}
