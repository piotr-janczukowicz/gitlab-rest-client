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
public record GitLabProjectRunnersListFilter(
        @Deprecated @Nullable GitLabProjectRunnersListScope scope,
        @Nullable GitLabProjectRunnersListType type,
        @Nullable Boolean paused,
        @Nullable GitLabProjectRunnersListStatus status,
        @Nullable List<String> tagList,
        @Nullable String versionPrefix) {
    public GitLabProjectRunnersListFilter {
        tagList = ListUtils.copy(tagList);
        requireMatches(versionPrefix, GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "versionPrefix");
    }

    public static GitLabProjectRunnersListFilter empty() {
        return GitLabProjectRunnersListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabProjectRunnersListScope::value)
                .value("type", type, GitLabProjectRunnersListType::value)
                .value("paused", paused)
                .value("status", status, GitLabProjectRunnersListStatus::value)
                .list("tag_list", tagList)
                .text("version_prefix", versionPrefix)
                .build();
    }
}
