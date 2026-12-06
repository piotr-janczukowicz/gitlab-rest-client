package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import java.time.Instant;

public final class BatchedBackgroundMigrationsCatalogFixtures {

    private BatchedBackgroundMigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBatchedBackgroundMigration batchedBackgroundMigration() {
        return GitLabBatchedBackgroundMigrationBuilder.builder()
                .id("1234")
                .jobClassName("CopyColumnUsingBackgroundMigrationJob")
                .tableName("events")
                .columnName("id")
                .status(GitLabBatchedBackgroundMigrationStatus.PAUSED)
                .progress(1.5)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .estimatedTimeRemaining("1 day")
                .build();
    }

    public static GitLabBatchedBackgroundMigrationsGetFilter batchedBackgroundMigrationsGetFilter() {
        return GitLabBatchedBackgroundMigrationsGetFilterBuilder.builder()
                .database(GitLabBatchedBackgroundMigrationsGetDatabase.MAIN)
                .build();
    }

    public static GitLabBatchedBackgroundMigrationsListFilter batchedBackgroundMigrationsListFilter() {
        return GitLabBatchedBackgroundMigrationsListFilterBuilder.builder()
                .database(GitLabBatchedBackgroundMigrationsListDatabase.MAIN)
                .jobClassName("job_class_name")
                .build();
    }

    public static GitLabBatchedBackgroundMigrationsPausePayload batchedBackgroundMigrationsPausePayload() {
        return GitLabBatchedBackgroundMigrationsPausePayloadBuilder.builder()
                .database(GitLabBatchedBackgroundMigrationsPauseDatabase.MAIN)
                .build();
    }

    public static GitLabBatchedBackgroundMigrationsResumePayload batchedBackgroundMigrationsResumePayload() {
        return GitLabBatchedBackgroundMigrationsResumePayloadBuilder.builder()
                .database(GitLabBatchedBackgroundMigrationsResumeDatabase.MAIN)
                .build();
    }

    public static GitLabBatchedBackgroundOperation batchedBackgroundOperation() {
        return GitLabBatchedBackgroundOperationBuilder.builder()
                .id("<cluster>:<partition_id>:<id/uuid>")
                .partition(1)
                .jobClassName("UsersDeleteUnconfirmedSecondaryEmails")
                .tableName("users")
                .columnName("id")
                .status("active")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .onHoldUntil(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabBatchedMigrationGetFilter batchedMigrationGetFilter() {
        return GitLabBatchedMigrationGetFilterBuilder.builder()
                .database(GitLabBatchedMigrationGetDatabase.MAIN)
                .build();
    }

    public static GitLabBatchedMigrationListFilter batchedMigrationListFilter() {
        return GitLabBatchedMigrationListFilterBuilder.builder()
                .database(GitLabBatchedMigrationListDatabase.MAIN)
                .jobClassName("job_class_name")
                .build();
    }

    public static GitLabBatchedMigrationRestartPayload batchedMigrationRestartPayload() {
        return GitLabBatchedMigrationRestartPayloadBuilder.builder()
                .database(GitLabBatchedMigrationRestartDatabase.MAIN)
                .build();
    }

    public static GitLabBatchedMigrationStopPayload batchedMigrationStopPayload() {
        return GitLabBatchedMigrationStopPayloadBuilder.builder()
                .database(GitLabBatchedMigrationStopDatabase.MAIN)
                .build();
    }
}
