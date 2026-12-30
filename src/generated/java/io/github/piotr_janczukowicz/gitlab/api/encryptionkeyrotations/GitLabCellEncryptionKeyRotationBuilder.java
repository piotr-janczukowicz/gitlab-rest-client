package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCellEncryptionKeyRotationBuilder {

    private GitLabCellEncryptionKeyRotationKeyFamily keyFamily;
    private GitLabCellEncryptionKeyRotationStatus status;
    private String rotationId;
    private Instant firstSeenAt;
    private Boolean completed;
    private Instant completedAt;
    private List<GitLabCellEncryptionKeyRotationTable> tables;

    private GitLabCellEncryptionKeyRotationBuilder() {}

    public static GitLabCellEncryptionKeyRotationBuilder builder() {
        return new GitLabCellEncryptionKeyRotationBuilder();
    }

    public static GitLabCellEncryptionKeyRotationBuilder builder(final GitLabCellEncryptionKeyRotation from) {
        return new GitLabCellEncryptionKeyRotationBuilder()
                .keyFamily(from.keyFamily())
                .status(from.status())
                .rotationId(from.rotationId())
                .firstSeenAt(from.firstSeenAt())
                .completed(from.completed())
                .completedAt(from.completedAt())
                .tables(from.tables());
    }

    public GitLabCellEncryptionKeyRotationBuilder keyFamily(final GitLabCellEncryptionKeyRotationKeyFamily keyFamily) {
        this.keyFamily = keyFamily;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder status(final GitLabCellEncryptionKeyRotationStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder rotationId(final String rotationId) {
        this.rotationId = rotationId;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder firstSeenAt(final Instant firstSeenAt) {
        this.firstSeenAt = firstSeenAt;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder completed(final Boolean completed) {
        this.completed = completed;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitLabCellEncryptionKeyRotationBuilder tables(final List<GitLabCellEncryptionKeyRotationTable> tables) {
        this.tables = tables;
        return this;
    }

    public GitLabCellEncryptionKeyRotation build() {
        return new GitLabCellEncryptionKeyRotation(keyFamily, status, rotationId, firstSeenAt, completed, completedAt, tables);
    }
}
