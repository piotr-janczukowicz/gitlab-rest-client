package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDependenciesListFilter(
        @Nullable List<GitLabProjectDependenciesListPackageManager> packageManager) {
    public GitLabProjectDependenciesListFilter {
        packageManager = ListUtils.copy(packageManager);
    }

    public static GitLabProjectDependenciesListFilter empty() {
        return GitLabProjectDependenciesListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("package_manager", packageManager, GitLabProjectDependenciesListPackageManager::value)
                .build();
    }
}
