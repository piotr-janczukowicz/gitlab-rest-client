package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesUpdatePayload(
        String branch,
        String commitMessage,
        String content,
        @Nullable String authorEmail,
        @Nullable String authorName,
        @Nullable GitLabProjectRepositoryFilesUpdateEncoding encoding,
        @Nullable Boolean executeFilemode,
        @Nullable String startBranch,
        @Nullable String lastCommitId) {
    public GitLabProjectRepositoryFilesUpdatePayload {
        requireNonNull(branch, "branch");
        requireNonNull(commitMessage, "commitMessage");
        requireNonNull(content, "content");
    }
}
