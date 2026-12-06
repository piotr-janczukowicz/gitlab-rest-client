package io.github.piotr_janczukowicz.gitlab.api.searchadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabSearchMigrationBuilder {

    private Integer version;
    private String name;
    private Instant startedAt;
    private Instant completedAt;
    private Boolean completed;
    private Boolean obsolete;
    private Map<String, Object> migrationState;

    private GitLabSearchMigrationBuilder() {}

    public static GitLabSearchMigrationBuilder builder() {
        return new GitLabSearchMigrationBuilder();
    }

    public static GitLabSearchMigrationBuilder builder(final GitLabSearchMigration from) {
        return new GitLabSearchMigrationBuilder()
                .version(from.version())
                .name(from.name())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt())
                .completed(from.completed())
                .obsolete(from.obsolete())
                .migrationState(from.migrationState());
    }

    public GitLabSearchMigrationBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabSearchMigrationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSearchMigrationBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabSearchMigrationBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitLabSearchMigrationBuilder completed(final Boolean completed) {
        this.completed = completed;
        return this;
    }

    public GitLabSearchMigrationBuilder obsolete(final Boolean obsolete) {
        this.obsolete = obsolete;
        return this;
    }

    public GitLabSearchMigrationBuilder migrationState(final Map<String, Object> migrationState) {
        this.migrationState = migrationState;
        return this;
    }

    public GitLabSearchMigration build() {
        return new GitLabSearchMigration(version, name, startedAt, completedAt, completed, obsolete, migrationState);
    }
}
