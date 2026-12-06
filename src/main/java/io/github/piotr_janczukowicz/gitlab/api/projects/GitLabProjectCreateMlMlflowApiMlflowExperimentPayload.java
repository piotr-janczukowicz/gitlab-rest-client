package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowExperimentPayload(
        String name,
        @Nullable List<GitLabProjectCreateMlMlflowApiMlflowExperimentTag> tags,
        @Nullable String artifactLocation) {
    public GitLabProjectCreateMlMlflowApiMlflowExperimentPayload {
        requireNonNull(name, "name");
        tags = ListUtils.copy(tags);
    }
}
