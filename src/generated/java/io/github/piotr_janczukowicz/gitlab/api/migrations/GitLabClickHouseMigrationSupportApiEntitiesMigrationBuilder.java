package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder {

    private Integer version;
    private String name;
    private String filename;

    private GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder() {}

    public static GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder builder() {
        return new GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder();
    }

    public static GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder builder(final GitLabClickHouseMigrationSupportApiEntitiesMigration from) {
        return new GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder()
                .version(from.version())
                .name(from.name())
                .filename(from.filename());
    }

    public GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder version(final Integer version) {
        this.version = version;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabClickHouseMigrationSupportApiEntitiesMigration build() {
        return new GitLabClickHouseMigrationSupportApiEntitiesMigration(version, name, filename);
    }
}
