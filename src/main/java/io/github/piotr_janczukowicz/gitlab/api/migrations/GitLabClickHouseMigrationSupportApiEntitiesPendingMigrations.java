package io.github.piotr_janczukowicz.gitlab.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations(
        @Nullable List<GitLabClickHouseMigrationSupportApiEntitiesMigration> pendingMigrations,
        @Nullable String database,
        @Nullable Integer totalPending) {}
