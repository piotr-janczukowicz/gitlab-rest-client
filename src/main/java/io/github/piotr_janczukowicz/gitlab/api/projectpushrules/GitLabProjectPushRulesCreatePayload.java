package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPushRulesCreatePayload(
        @Nullable Boolean denyDeleteTag,
        @Nullable Boolean memberCheck,
        @Nullable Boolean preventSecrets,
        @Nullable String commitMessageRegex,
        @Nullable String commitMessageNegativeRegex,
        @Nullable String branchNameRegex,
        @Nullable String authorEmailRegex,
        @Nullable String fileNameRegex,
        @Nullable Long maxFileSize,
        @Nullable Boolean commitCommitterCheck,
        @Nullable Boolean commitCommitterNameCheck,
        @Nullable Boolean rejectUnsignedCommits,
        @Nullable Boolean rejectNonDcoCommits) {
    public GitLabProjectPushRulesCreatePayload {
        if (denyDeleteTag == null
                && memberCheck == null
                && preventSecrets == null
                && commitMessageRegex == null
                && commitMessageNegativeRegex == null
                && branchNameRegex == null
                && authorEmailRegex == null
                && fileNameRegex == null
                && maxFileSize == null
                && commitCommitterCheck == null
                && commitCommitterNameCheck == null
                && rejectUnsignedCommits == null
                && rejectNonDcoCommits == null) {
            throw new IllegalArgumentException(
                    "at least one of denyDeleteTag, memberCheck, preventSecrets, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits or rejectNonDcoCommits is required");
        }
    }
}
