package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPushRule(
        @Nullable Long id,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable String commitMessageRegex,
        @Nullable String commitMessageNegativeRegex,
        @Nullable String branchNameRegex,
        @Nullable Boolean denyDeleteTag,
        @Nullable Boolean memberCheck,
        @Nullable Boolean preventSecrets,
        @Nullable String authorEmailRegex,
        @Nullable String fileNameRegex,
        @Nullable Long maxFileSize,
        @Nullable Boolean commitCommitterCheck,
        @Nullable Boolean commitCommitterNameCheck,
        @Nullable Boolean rejectUnsignedCommits,
        @Nullable Boolean rejectNonDcoCommits) {}
