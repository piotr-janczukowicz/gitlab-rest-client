package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserStarredProjectsListFilter(
        @Nullable GitLabUserStarredProjectsListOrderBy orderBy,
        @Nullable GitLabUserStarredProjectsListSort sort,
        @Nullable Boolean archived,
        @Nullable GitLabVisibility visibility,
        @Nullable String search,
        @Nullable Boolean searchNamespaces,
        @Nullable Boolean owned,
        @Nullable Boolean starred,
        @Nullable Boolean imported,
        @Nullable Boolean membership,
        @Nullable Boolean withIssuesEnabled,
        @Nullable Boolean withMergeRequestsEnabled,
        @Nullable String withProgrammingLanguage,
        @Nullable GitLabUserStarredProjectsListMinAccessLevel minAccessLevel,
        @Nullable Integer idAfter,
        @Nullable Integer idBefore,
        @Nullable Instant lastActivityAfter,
        @Nullable Instant lastActivityBefore,
        @Nullable String repositoryStorage,
        @Nullable List<String> topic,
        @Nullable Long topicId,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Boolean includePendingDelete,
        @Nullable LocalDate markedForDeletionOn,
        @Nullable Boolean active,
        @Nullable Boolean wikiChecksumFailed,
        @Nullable Boolean repositoryChecksumFailed,
        @Nullable Boolean includeHidden,
        @Nullable Boolean simple,
        @Nullable Boolean statistics,
        @Nullable Boolean withCustomAttributes,

        @Nullable Map<String, Object> customAttributes) {
    public GitLabUserStarredProjectsListFilter {
        topic = ListUtils.copy(topic);
        customAttributes = MapUtils.deepCopy(customAttributes);
    }

    public static GitLabUserStarredProjectsListFilter empty() {
        return GitLabUserStarredProjectsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("order_by", orderBy, GitLabUserStarredProjectsListOrderBy::value)
                .value("sort", sort, GitLabUserStarredProjectsListSort::value)
                .value("archived", archived)
                .value("visibility", visibility, GitLabVisibility::value)
                .text("search", search)
                .value("search_namespaces", searchNamespaces)
                .value("owned", owned)
                .value("starred", starred)
                .value("imported", imported)
                .value("membership", membership)
                .value("with_issues_enabled", withIssuesEnabled)
                .value("with_merge_requests_enabled", withMergeRequestsEnabled)
                .text("with_programming_language", withProgrammingLanguage)
                .value("min_access_level", minAccessLevel, GitLabUserStarredProjectsListMinAccessLevel::value)
                .value("id_after", idAfter)
                .value("id_before", idBefore)
                .value("last_activity_after", lastActivityAfter)
                .value("last_activity_before", lastActivityBefore)
                .text("repository_storage", repositoryStorage)
                .list("topic", topic)
                .value("topic_id", topicId)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("include_pending_delete", includePendingDelete)
                .value("marked_for_deletion_on", markedForDeletionOn)
                .value("active", active)
                .value("wiki_checksum_failed", wikiChecksumFailed)
                .value("repository_checksum_failed", repositoryChecksumFailed)
                .value("include_hidden", includeHidden)
                .value("simple", simple)
                .value("statistics", statistics)
                .value("with_custom_attributes", withCustomAttributes)
                .map("custom_attributes", customAttributes)
                .build();
    }
}
