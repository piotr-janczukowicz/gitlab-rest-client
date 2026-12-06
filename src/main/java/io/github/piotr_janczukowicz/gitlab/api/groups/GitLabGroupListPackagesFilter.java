package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListPackagesFilter(
        @Nullable Boolean excludeSubgroups,
        @Nullable GitLabGroupListPackagesOrderBy orderBy,
        @Nullable GitLabGroupListPackagesSort sort,
        @Nullable GitLabPackageType packageType,
        @Nullable String packageName,
        @Nullable String packageVersion,
        @Nullable Boolean includeVersionless,
        @Nullable GitLabGroupListPackagesStatus status) {
    public static GitLabGroupListPackagesFilter empty() {
        return GitLabGroupListPackagesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("exclude_subgroups", excludeSubgroups)
                .value("order_by", orderBy, GitLabGroupListPackagesOrderBy::value)
                .value("sort", sort, GitLabGroupListPackagesSort::value)
                .value("package_type", packageType, GitLabPackageType::value)
                .text("package_name", packageName)
                .text("package_version", packageVersion)
                .value("include_versionless", includeVersionless)
                .value("status", status, GitLabGroupListPackagesStatus::value)
                .build();
    }
}
