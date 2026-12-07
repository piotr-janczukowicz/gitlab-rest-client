package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesCreatePayload(
        String branch,
        String commitMessage,
        String content,
        @Nullable String authorEmail,
        @Nullable String authorName,
        @Nullable GitLabProjectRepositoryFilesCreateEncoding encoding,
        @Nullable Boolean executeFilemode,
        @Nullable String startBranch) {
    public GitLabProjectRepositoryFilesCreatePayload {
        requireNonNull(branch, "branch");
        requireNonNull(commitMessage, "commitMessage");
        requireNonNull(content, "content");
    }
}
