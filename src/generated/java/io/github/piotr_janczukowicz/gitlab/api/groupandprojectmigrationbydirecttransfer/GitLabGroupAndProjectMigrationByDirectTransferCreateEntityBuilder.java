package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder {

    private GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType sourceType;
    private String sourceFullPath;
    private String destinationNamespace;
    private String destinationSlug;
    private String destinationName;
    private Boolean migrateProjects;
    private Boolean migrateMemberships;

    private GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder() {}

    public static GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder builder() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder();
    }

    public static GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder builder(final GitLabGroupAndProjectMigrationByDirectTransferCreateEntity from) {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder()
                .sourceType(from.sourceType())
                .sourceFullPath(from.sourceFullPath())
                .destinationNamespace(from.destinationNamespace())
                .destinationSlug(from.destinationSlug())
                .destinationName(from.destinationName())
                .migrateProjects(from.migrateProjects())
                .migrateMemberships(from.migrateMemberships());
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder sourceType(final GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder sourceFullPath(final String sourceFullPath) {
        this.sourceFullPath = sourceFullPath;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder destinationNamespace(final String destinationNamespace) {
        this.destinationNamespace = destinationNamespace;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder destinationSlug(final String destinationSlug) {
        this.destinationSlug = destinationSlug;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder destinationName(final String destinationName) {
        this.destinationName = destinationName;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder migrateProjects(final Boolean migrateProjects) {
        this.migrateProjects = migrateProjects;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder migrateMemberships(final Boolean migrateMemberships) {
        this.migrateMemberships = migrateMemberships;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntity build() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateEntity(sourceType, sourceFullPath, destinationNamespace, destinationSlug, destinationName, migrateProjects, migrateMemberships);
    }
}
