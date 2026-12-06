package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAndProjectMigrationByDirectTransferListFilter(
        @Nullable GitLabGroupAndProjectMigrationByDirectTransferListSort sort,
        @Nullable GitLabGroupAndProjectMigrationByDirectTransferListStatus status) {
    public static GitLabGroupAndProjectMigrationByDirectTransferListFilter empty() {
        return GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabGroupAndProjectMigrationByDirectTransferListSort::value)
                .value("status", status, GitLabGroupAndProjectMigrationByDirectTransferListStatus::value)
                .build();
    }
}
