package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowExperiment(
        @Nullable String experimentId,
        @Nullable String name,
        @Nullable String lifecycleStage,
        @Nullable String artifactLocation,
        @Nullable List<GitLabMlMlflowKeyValue> tags) {}
