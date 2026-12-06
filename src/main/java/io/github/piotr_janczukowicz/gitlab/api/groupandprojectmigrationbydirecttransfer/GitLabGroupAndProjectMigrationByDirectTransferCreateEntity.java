package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAndProjectMigrationByDirectTransferCreateEntity(
        GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType sourceType,
        String sourceFullPath,
        String destinationNamespace,
        @Nullable String destinationSlug,
        @Deprecated @Nullable String destinationName,
        @Nullable Boolean migrateProjects,
        @Nullable Boolean migrateMemberships) {
    public GitLabGroupAndProjectMigrationByDirectTransferCreateEntity {
        requireNonNull(sourceType, "sourceType");
        requireNonNull(sourceFullPath, "sourceFullPath");
        requireNonNull(destinationNamespace, "destinationNamespace");
        if (destinationSlug == null && destinationName == null) {
            throw new IllegalArgumentException("at least one of destinationSlug or destinationName is required");
        }
    }
}
