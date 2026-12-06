package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLogBatchMlMlflowApiMlflowRunPayload(
        String runId,
        @Nullable List<GitLabProjectLogBatchMlMlflowApiMlflowRunMetric> metrics,
        @Nullable List<GitLabProjectLogBatchMlMlflowApiMlflowRunParam> params,
        @Nullable List<GitLabProjectLogBatchMlMlflowApiMlflowRunTag> tags) {
    public GitLabProjectLogBatchMlMlflowApiMlflowRunPayload {
        requireNonNull(runId, "runId");
        metrics = ListUtils.copy(metrics);
        params = ListUtils.copy(params);
        tags = ListUtils.copy(tags);
    }
}
