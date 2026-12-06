package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesDeleteFilter(
        String branch,
        String commitMessage,
        @Nullable String startBranch,
        @Nullable String authorEmail,
        @Nullable String authorName,
        @Nullable String lastCommitId) {
    public GitLabProjectRepositoryFilesDeleteFilter {
        requireNotBlank(branch, "branch");
        requireNotBlank(commitMessage, "commitMessage");
    }

    public static GitLabProjectRepositoryFilesDeleteFilter of(final String branch, final String commitMessage) {
        return GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                .branch(branch)
                .commitMessage(commitMessage)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("branch", branch)
                .text("commit_message", commitMessage)
                .text("start_branch", startBranch)
                .text("author_email", authorEmail)
                .text("author_name", authorName)
                .text("last_commit_id", lastCommitId)
                .build();
    }
}
