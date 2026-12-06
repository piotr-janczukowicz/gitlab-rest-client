package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceSearchListFilter(
        String search,
        GitLabInstanceSearchListScope scope,
        @Nullable GitLabInstanceSearchListState state,
        @Nullable Boolean confidential,
        @Nullable List<String> type,
        @Nullable Boolean includeArchived,
        @Nullable List<GitLabInstanceSearchListField> fields,
        @Nullable Boolean excludeForks,
        @Nullable Integer numContextLines,
        @Nullable Boolean regex,
        @Nullable String sourceBranch,
        @Nullable String targetBranch,
        @Nullable String authorUsername,
        @Nullable List<String> labelName,
        @JsonProperty("not[source_branch]") @Nullable String notSourceBranch,
        @JsonProperty("not[target_branch]") @Nullable String notTargetBranch,
        @JsonProperty("not[author_username]") @Nullable String notAuthorUsername) {
    public GitLabInstanceSearchListFilter {
        requireNotBlank(search, "search");
        requireNonNull(scope, "scope");
        type = ListUtils.copy(type);
        fields = ListUtils.copy(fields);
        requireBetween(numContextLines, 0, 20, "numContextLines");
        labelName = ListUtils.copy(requireSizeAtMost(labelName, 30, "labelName"));
    }

    public static GitLabInstanceSearchListFilter of(final String search, final GitLabInstanceSearchListScope scope) {
        return GitLabInstanceSearchListFilterBuilder.builder()
                .search(search)
                .scope(scope)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("search", search)
                .value("scope", scope, GitLabInstanceSearchListScope::value)
                .value("state", state, GitLabInstanceSearchListState::value)
                .value("confidential", confidential)
                .list("type", type)
                .value("include_archived", includeArchived)
                .list("fields", fields, GitLabInstanceSearchListField::value)
                .value("exclude_forks", excludeForks)
                .value("num_context_lines", numContextLines)
                .value("regex", regex)
                .text("source_branch", sourceBranch)
                .text("target_branch", targetBranch)
                .text("author_username", authorUsername)
                .list("label_name", labelName)
                .text("not[source_branch]", notSourceBranch)
                .text("not[target_branch]", notTargetBranch)
                .text("not[author_username]", notAuthorUsername)
                .build();
    }
}
