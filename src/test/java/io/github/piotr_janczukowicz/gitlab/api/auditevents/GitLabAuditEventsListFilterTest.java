package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsListFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenEntityTypeIsNull() {
        final GitLabAuditEventsListFilterBuilder builder = GitLabAuditEventsListFilterBuilder.builder(
                        GitLabAuditEventsListFilterBuilder.builder()
                                .entityType(GitLabAuditEventsListEntityType.PROJECT)
                                .entityId(3_000_000_000L)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .build())
                .entityType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("entityType");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabAuditEventsListFilter filter = GitLabAuditEventsListFilterBuilder.builder()
                .entityType(GitLabAuditEventsListEntityType.PROJECT)
                .entityId(3_000_000_000L)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("entity_type", "Project"),
                        Map.entry("entity_id", "3000000000"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabAuditEventsListFilter filter =
                GitLabAuditEventsListFilter.of(GitLabAuditEventsListEntityType.PROJECT);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("entity_type", "Project"));
    }
}
