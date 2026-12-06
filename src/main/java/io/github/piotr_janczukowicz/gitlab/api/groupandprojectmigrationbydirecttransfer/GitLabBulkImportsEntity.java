package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImportsEntity(
        @Nullable Long id,
        @Nullable Long bulkImportId,
        @Nullable GitLabBulkImportsEntityStatus status,
        @Nullable GitLabBulkImportsEntityType entityType,
        @Nullable String sourceFullPath,
        @Nullable String destinationFullPath,
        @Nullable String destinationName,
        @Nullable String destinationSlug,
        @Nullable String destinationNamespace,
        @Nullable Long parentId,
        @Nullable Long namespaceId,
        @Nullable Long projectId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable List<GitLabBulkImportsEntityFailure> failures,
        @Nullable Boolean migrateProjects,
        @Nullable Boolean migrateMemberships,
        @Nullable Boolean hasFailures,

        @Nullable Map<String, Object> stats) {}
