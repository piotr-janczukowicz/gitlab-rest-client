package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBulkImportEntityListFilter(@Nullable GitLabBulkImportEntityListStatus status) {
    public static GitLabBulkImportEntityListFilter empty() {
        return GitLabBulkImportEntityListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("status", status, GitLabBulkImportEntityListStatus::value)
                .build();
    }
}
