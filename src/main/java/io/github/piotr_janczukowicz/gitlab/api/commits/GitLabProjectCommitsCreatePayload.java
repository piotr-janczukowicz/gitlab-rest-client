package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsCreatePayload(
        GitLabProjectCommitsCreateState state,
        @Nullable String ref,
        @Nullable String targetUrl,
        @Nullable String description,
        @Nullable String name,
        @Nullable String context,
        @Nullable Double coverage,
        @Nullable Long pipelineId) {
    public GitLabProjectCommitsCreatePayload {
        requireNonNull(state, "state");
    }
}
