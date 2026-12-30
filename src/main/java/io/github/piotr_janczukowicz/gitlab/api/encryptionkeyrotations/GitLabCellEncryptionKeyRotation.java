package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCellEncryptionKeyRotation(
        @Nullable GitLabCellEncryptionKeyRotationKeyFamily keyFamily,
        @Nullable GitLabCellEncryptionKeyRotationStatus status,
        @Nullable String rotationId,
        @Nullable Instant firstSeenAt,
        @Nullable Boolean completed,
        @Nullable Instant completedAt,
        @Nullable List<GitLabCellEncryptionKeyRotationTable> tables) {}
