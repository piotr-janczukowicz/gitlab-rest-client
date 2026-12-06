package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable List<GitLabProjectCreateMlMlflowApiMlflowModelVersionTag> tags,
        @Nullable String runId) {
    public GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload {
        tags = ListUtils.copy(tags);
    }
}
