package io.github.piotr_janczukowicz.gitlab.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClickHouseMigrationSupportApiEntitiesMigration(
        @Nullable Integer version,
        @Nullable String name,
        @Nullable String filename) {}
