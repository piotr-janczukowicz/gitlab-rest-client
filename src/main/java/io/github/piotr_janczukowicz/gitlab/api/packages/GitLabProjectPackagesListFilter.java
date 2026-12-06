package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPackagesListFilter(
        @Nullable GitLabProjectPackagesListOrderBy orderBy,
        @Nullable GitLabProjectPackagesListSort sort,
        @Nullable GitLabPackageType packageType,
        @Nullable String packageName,
        @Nullable String packageVersion,
        @Nullable Boolean includeVersionless,
        @Nullable GitLabProjectPackagesListStatus status) {
    public static GitLabProjectPackagesListFilter empty() {
        return GitLabProjectPackagesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabProjectPackagesListOrderBy::value)
                .value("sort", sort, GitLabProjectPackagesListSort::value)
                .value("package_type", packageType, GitLabPackageType::value)
                .text("package_name", packageName)
                .text("package_version", packageVersion)
                .value("include_versionless", includeVersionless)
                .value("status", status, GitLabProjectPackagesListStatus::value)
                .build();
    }
}
