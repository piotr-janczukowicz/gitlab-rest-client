package io.github.piotr_janczukowicz.gitlab.api.searchadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSearchMigration(
        @Nullable Integer version,
        @Nullable String name,
        @Nullable Instant startedAt,
        @Nullable Instant completedAt,
        @Nullable Boolean completed,
        @Nullable Boolean obsolete,

        @Nullable Map<String, Object> migrationState) {}
