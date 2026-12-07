package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersListImportsFilter(
        @Nullable GitLabOfflineTransfersListImportsSort sort,
        @Nullable GitLabOfflineTransfersListImportsStatus status) {
    public static GitLabOfflineTransfersListImportsFilter empty() {
        return GitLabOfflineTransfersListImportsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabOfflineTransfersListImportsSort::value)
                .value("status", status, GitLabOfflineTransfersListImportsStatus::value)
                .build();
    }
}
