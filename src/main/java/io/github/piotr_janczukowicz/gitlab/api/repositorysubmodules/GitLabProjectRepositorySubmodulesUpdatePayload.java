package io.github.piotr_janczukowicz.gitlab.api.repositorysubmodules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositorySubmodulesUpdatePayload(
        String commitSha, String branch, @Nullable String commitMessage) {
    public GitLabProjectRepositorySubmodulesUpdatePayload {
        requireNonNull(commitSha, "commitSha");
        requireNonNull(branch, "branch");
    }
}
