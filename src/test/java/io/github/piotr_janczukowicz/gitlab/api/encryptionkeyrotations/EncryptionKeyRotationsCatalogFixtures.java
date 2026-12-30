package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import java.time.Instant;
import java.util.List;

public final class EncryptionKeyRotationsCatalogFixtures {

    private EncryptionKeyRotationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCellEncryptionKeyRotation cellEncryptionKeyRotation() {
        return GitLabCellEncryptionKeyRotationBuilder.builder()
                .keyFamily(GitLabCellEncryptionKeyRotationKeyFamily.DB_KEY_BASE)
                .status(GitLabCellEncryptionKeyRotationStatus.NO_ROTATION)
                .rotationId("3f9a1c0d2b7e4a65")
                .firstSeenAt(Instant.parse("2026-01-01T00:00:00Z"))
                .completed(true)
                .completedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tables(List.of(cellEncryptionKeyRotationTable()))
                .build();
    }

    public static GitLabCellEncryptionKeyRotationTable cellEncryptionKeyRotationTable() {
        return GitLabCellEncryptionKeyRotationTableBuilder.builder()
                .tableName("web_hooks")
                .status(GitLabCellEncryptionKeyRotationTableStatus.FIRST_PASS)
                .pass(1)
                .build();
    }
}
