package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class ProjectForksCatalogFixtures {

    private ProjectForksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectForksCreatePayload projectForksCreatePayload() {
        return GitLabProjectForksCreatePayloadBuilder.builder()
                .namespace("gitlab")
                .namespaceId(3_000_000_000L)
                .namespacePath("new_path/gitlab")
                .path("fork")
                .name("Fork")
                .description("Description")
                .visibility(GitLabVisibility.PRIVATE)
                .mrDefaultTargetSelf(true)
                .branches("branches")
                .build();
    }

    public static GitLabProjectForksListFilter projectForksListFilter() {
        return GitLabProjectForksListFilterBuilder.builder()
                .orderBy(GitLabProjectForksListOrderBy.ID)
                .sort(GitLabProjectForksListSort.ASC)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .searchNamespaces(true)
                .owned(true)
                .starred(true)
                .imported(true)
                .membership(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withProgrammingLanguage("with_programming_language")
                .minAccessLevel(GitLabProjectForksListMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .topic(List.of("topic"))
                .topicId(3_000_000_000L)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .includePendingDelete(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .wikiChecksumFailed(true)
                .repositoryChecksumFailed(true)
                .includeHidden(true)
                .simple(true)
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }
}
