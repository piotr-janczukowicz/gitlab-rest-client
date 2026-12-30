package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder {

    private List<GitLabClickHouseMigrationSupportApiEntitiesMigration> pendingMigrations;
    private String database;
    private Integer totalPending;

    private GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder() {}

    public static GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder builder() {
        return new GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder();
    }

    public static GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder builder(final GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations from) {
        return new GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder()
                .pendingMigrations(from.pendingMigrations())
                .database(from.database())
                .totalPending(from.totalPending());
    }

    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder pendingMigrations(final List<GitLabClickHouseMigrationSupportApiEntitiesMigration> pendingMigrations) {
        this.pendingMigrations = pendingMigrations;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder database(final String database) {
        this.database = database;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder totalPending(final Integer totalPending) {
        this.totalPending = totalPending;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations build() {
        return new GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations(pendingMigrations, database, totalPending);
    }
}
