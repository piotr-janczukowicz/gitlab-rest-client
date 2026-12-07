package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersListExportsFilter(
        @Nullable GitLabOfflineTransfersListExportsSort sort,
        @Nullable GitLabOfflineTransfersListExportsStatus status) {
    public static GitLabOfflineTransfersListExportsFilter empty() {
        return GitLabOfflineTransfersListExportsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("sort", sort, GitLabOfflineTransfersListExportsSort::value)
                .value("status", status, GitLabOfflineTransfersListExportsStatus::value)
                .build();
    }
}
