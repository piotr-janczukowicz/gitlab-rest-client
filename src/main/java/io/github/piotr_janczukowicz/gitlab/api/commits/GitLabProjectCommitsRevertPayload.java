package io.github.piotr_janczukowicz.gitlab.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCommitsRevertPayload(
        String branch, @Nullable Boolean dryRun) {
    public GitLabProjectCommitsRevertPayload {
        requireNonNull(branch, "branch");
        requireMinLength(branch, 1, "branch");
    }
}
