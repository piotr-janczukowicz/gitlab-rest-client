package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupListRunnersFilter(
        @Nullable GitLabGroupListRunnersType type,
        @Nullable Boolean paused,
        @Nullable GitLabGroupListRunnersStatus status,
        @Nullable List<String> tagList,
        @Nullable String versionPrefix) {
    public GitLabGroupListRunnersFilter {
        tagList = ListUtils.copy(tagList);
        requireMatches(versionPrefix, GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "versionPrefix");
    }

    public static GitLabGroupListRunnersFilter empty() {
        return GitLabGroupListRunnersFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("type", type, GitLabGroupListRunnersType::value)
                .value("paused", paused)
                .value("status", status, GitLabGroupListRunnersStatus::value)
                .list("tag_list", tagList)
                .text("version_prefix", versionPrefix)
                .build();
    }
}
