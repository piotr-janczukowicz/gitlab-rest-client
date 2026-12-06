package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPackagesListPackageFilesFilter(
        @Nullable GitLabProjectPackagesListPackageFilesOrderBy orderBy,
        @Nullable GitLabProjectPackagesListPackageFilesSort sort) {
    public static GitLabProjectPackagesListPackageFilesFilter empty() {
        return GitLabProjectPackagesListPackageFilesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectPackagesListPackageFilesOrderBy::value)
                .value("sort", sort, GitLabProjectPackagesListPackageFilesSort::value)
                .build();
    }
}
