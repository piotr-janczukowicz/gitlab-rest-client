package io.github.piotr_janczukowicz.gitlab.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeploymentsListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectDeploymentsListFilter filter = GitLabProjectDeploymentsListFilterBuilder.builder()
                .orderBy(GitLabProjectDeploymentsListOrderBy.ID)
                .sort(GitLabProjectDeploymentsListSort.ASC)
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .status(GitLabDeploymentStatus.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"),
                        Map.entry("updated_after", "2026-01-01T00:00:00Z"),
                        Map.entry("updated_before", "2026-01-01T00:00:00Z"),
                        Map.entry("finished_after", "2026-01-01T00:00:00Z"),
                        Map.entry("finished_before", "2026-01-01T00:00:00Z"),
                        Map.entry("environment", "environment"),
                        Map.entry("status", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectDeploymentsListFilter filter = GitLabProjectDeploymentsListFilterBuilder.builder()
                .orderBy(GitLabProjectDeploymentsListOrderBy.ID)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectDeploymentsListFilter filter = GitLabProjectDeploymentsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
