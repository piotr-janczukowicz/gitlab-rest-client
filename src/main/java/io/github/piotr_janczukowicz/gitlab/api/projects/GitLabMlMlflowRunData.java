package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMlMlflowRunData(
        @Nullable List<GitLabMlMlflowMetric> metrics,
        @Nullable List<GitLabMlMlflowKeyValue> params,
        @Nullable List<GitLabMlMlflowKeyValue> tags) {}
