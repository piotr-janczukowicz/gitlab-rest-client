package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiCatalogListBundledComponentsFilter(
        @Nullable String cursor,
        @Nullable GitLabCiCatalogListBundledComponentsOrderBy orderBy,
        @Nullable GitLabCiCatalogListBundledComponentsSort sort) {
    public static GitLabCiCatalogListBundledComponentsFilter empty() {
        return GitLabCiCatalogListBundledComponentsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("cursor", cursor)
                .value("order_by", orderBy, GitLabCiCatalogListBundledComponentsOrderBy::value)
                .value("sort", sort, GitLabCiCatalogListBundledComponentsSort::value)
                .build();
    }
}
