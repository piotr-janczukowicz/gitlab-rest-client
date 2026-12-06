package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDataManagementListFilter(
        @Nullable List<String> identifiers,
        @Nullable GitLabDataManagementListChecksumState checksumState,
        @Nullable String cursor,
        @Nullable GitLabDataManagementListSort sort) {
    public GitLabDataManagementListFilter {
        identifiers = ListUtils.copy(identifiers);
    }

    public static GitLabDataManagementListFilter empty() {
        return GitLabDataManagementListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("identifiers", identifiers)
                .value("checksum_state", checksumState, GitLabDataManagementListChecksumState::value)
                .text("cursor", cursor)
                .value("sort", sort, GitLabDataManagementListSort::value)
                .build();
    }
}
