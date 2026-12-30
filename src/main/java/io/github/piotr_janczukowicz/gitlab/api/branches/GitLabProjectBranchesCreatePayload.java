package io.github.piotr_janczukowicz.gitlab.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBranchesCreatePayload(
        String branch, String ref, @Nullable Boolean skipCi) {
    public GitLabProjectBranchesCreatePayload {
        requireNonNull(branch, "branch");
        requireMinLength(branch, 1, "branch");
        requireNonNull(ref, "ref");
        requireMinLength(ref, 1, "ref");
    }
}
