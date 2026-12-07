package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsCreateCommitsAction(
        GitLabProjectCommitsCreateCommitsActionAction action,
        String filePath,
        @Nullable String content,
        @Nullable GitLabProjectCommitsCreateCommitsActionEncoding encoding,
        @Nullable Boolean executeFilemode,
        @Nullable String lastCommitId,
        @Nullable String previousPath) {
    public GitLabProjectCommitsCreateCommitsAction {
        requireNonNull(action, "action");
        requireNonNull(filePath, "filePath");
    }
}
