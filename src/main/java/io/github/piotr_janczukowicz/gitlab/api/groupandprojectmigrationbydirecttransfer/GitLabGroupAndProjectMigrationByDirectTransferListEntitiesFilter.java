package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter(
        @Nullable GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort sort,
        @Nullable GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus status) {
    public static GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter empty() {
        return GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort::value)
                .value("status", status, GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus::value)
                .build();
    }
}
