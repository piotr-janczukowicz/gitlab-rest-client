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
public record GitLabInstanceRunnersListAllFilter(
        @Deprecated @Nullable GitLabInstanceRunnersListAllScope scope,
        @Nullable GitLabInstanceRunnersListAllType type,
        @Nullable Boolean paused,
        @Nullable GitLabInstanceRunnersListAllStatus status,
        @Nullable List<String> tagList,
        @Nullable String versionPrefix) {
    public GitLabInstanceRunnersListAllFilter {
        tagList = ListUtils.copy(tagList);
        requireMatches(versionPrefix, GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "versionPrefix");
    }

    public static GitLabInstanceRunnersListAllFilter empty() {
        return GitLabInstanceRunnersListAllFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("scope", scope, GitLabInstanceRunnersListAllScope::value)
                .value("type", type, GitLabInstanceRunnersListAllType::value)
                .value("paused", paused)
                .value("status", status, GitLabInstanceRunnersListAllStatus::value)
                .list("tag_list", tagList)
                .text("version_prefix", versionPrefix)
                .build();
    }
}
