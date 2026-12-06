package io.github.piotr_janczukowicz.gitlab.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrganizationsListUsersFilter(
        @Nullable String cursor,
        @Nullable GitLabOrganizationsListUsersOrderBy orderBy,
        @Nullable GitLabOrganizationsListUsersSort sort) {
    public static GitLabOrganizationsListUsersFilter empty() {
        return GitLabOrganizationsListUsersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("cursor", cursor)
                .value("order_by", orderBy, GitLabOrganizationsListUsersOrderBy::value)
                .value("sort", sort, GitLabOrganizationsListUsersSort::value)
                .build();
    }
}
