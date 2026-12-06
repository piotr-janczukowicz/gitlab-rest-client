package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceServiceAccountsListFilter(
        @Nullable GitLabInstanceServiceAccountsListOrderBy orderBy,
        @Nullable GitLabInstanceServiceAccountsListSort sort) {
    public static GitLabInstanceServiceAccountsListFilter empty() {
        return GitLabInstanceServiceAccountsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabInstanceServiceAccountsListOrderBy::value)
                .value("sort", sort, GitLabInstanceServiceAccountsListSort::value)
                .build();
    }
}
