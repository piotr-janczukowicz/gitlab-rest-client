package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupServiceAccountsListFilter(
        @Nullable GitLabGroupServiceAccountsListOrderBy orderBy,
        @Nullable GitLabGroupServiceAccountsListSort sort) {
    public static GitLabGroupServiceAccountsListFilter empty() {
        return GitLabGroupServiceAccountsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabGroupServiceAccountsListOrderBy::value)
                .value("sort", sort, GitLabGroupServiceAccountsListSort::value)
                .build();
    }
}
