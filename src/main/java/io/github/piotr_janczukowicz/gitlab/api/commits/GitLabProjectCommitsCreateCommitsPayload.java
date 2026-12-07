package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsCreateCommitsPayload(
        String branch,
        String commitMessage,
        @Nullable List<GitLabProjectCommitsCreateCommitsAction> actions,
        @Nullable Boolean allowEmpty,
        @Nullable String authorEmail,
        @Nullable String authorName,
        @Nullable Boolean force,
        @Nullable String startBranch,
        @Nullable GitLabProjectCommitsCreateCommitsStartProject startProject,
        @Nullable String startSha,
        @Nullable Boolean stats) {
    public GitLabProjectCommitsCreateCommitsPayload {
        requireNonNull(branch, "branch");
        requireNonNull(commitMessage, "commitMessage");
        actions = ListUtils.copy(actions);
        if (startBranch != null && startSha != null) {
            throw new IllegalArgumentException("startBranch and startSha must not both be given");
        }
    }
}
