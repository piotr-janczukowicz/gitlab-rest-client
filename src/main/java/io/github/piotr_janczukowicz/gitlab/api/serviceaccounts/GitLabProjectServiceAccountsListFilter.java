package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectServiceAccountsListFilter(
        @Nullable GitLabProjectServiceAccountsListOrderBy orderBy,
        @Nullable GitLabProjectServiceAccountsListSort sort) {
    public static GitLabProjectServiceAccountsListFilter empty() {
        return GitLabProjectServiceAccountsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectServiceAccountsListOrderBy::value)
                .value("sort", sort, GitLabProjectServiceAccountsListSort::value)
                .build();
    }
}
