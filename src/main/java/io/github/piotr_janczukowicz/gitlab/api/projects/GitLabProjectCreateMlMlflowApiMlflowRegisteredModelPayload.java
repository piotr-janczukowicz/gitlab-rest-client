package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload(
        String name,
        @Nullable String description,
        @Nullable List<GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag> tags) {
    public GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload {
        requireNonNull(name, "name");
        tags = ListUtils.copy(tags);
    }
}
