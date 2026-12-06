package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersListFilter(
        @Deprecated @Nullable GitLabInstanceRunnersListScope scope,
        @Nullable GitLabInstanceRunnersListType type,
        @Nullable Boolean paused,
        @Nullable GitLabInstanceRunnersListStatus status,
        @Nullable List<String> tagList,
        @Nullable String versionPrefix) {
    public GitLabInstanceRunnersListFilter {
        tagList = ListUtils.copy(tagList);
        requireMatches(versionPrefix, GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "versionPrefix");
    }

    public static GitLabInstanceRunnersListFilter empty() {
        return GitLabInstanceRunnersListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabInstanceRunnersListScope::value)
                .value("type", type, GitLabInstanceRunnersListType::value)
                .value("paused", paused)
                .value("status", status, GitLabInstanceRunnersListStatus::value)
                .list("tag_list", tagList)
                .text("version_prefix", versionPrefix)
                .build();
    }
}
