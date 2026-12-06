package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListBillableMembersFilter(
        @Nullable String search, @Nullable GitLabGroupListBillableMembersSort sort) {
    public static GitLabGroupListBillableMembersFilter empty() {
        return GitLabGroupListBillableMembersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .value("sort", sort, GitLabGroupListBillableMembersSort::value)
                .build();
    }
}
