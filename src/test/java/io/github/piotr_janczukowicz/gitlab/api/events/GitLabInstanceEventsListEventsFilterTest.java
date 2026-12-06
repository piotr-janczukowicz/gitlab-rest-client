package io.github.piotr_janczukowicz.gitlab.api.events;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceEventsListEventsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceEventsListEventsFilter filter = GitLabInstanceEventsListEventsFilterBuilder.builder()
                .scope("scope")
                .action("action")
                .targetType(GitLabInstanceEventsListEventsTargetType.ISSUE)
                .before(LocalDate.parse("2026-01-01"))
                .after(LocalDate.parse("2026-01-01"))
                .sort(GitLabInstanceEventsListEventsSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("scope", "scope"),
                        Map.entry("action", "action"),
                        Map.entry("target_type", "issue"),
                        Map.entry("before", "2026-01-01"),
                        Map.entry("after", "2026-01-01"),
                        Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceEventsListEventsFilter filter = GitLabInstanceEventsListEventsFilterBuilder.builder()
                .scope("scope")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "scope"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceEventsListEventsFilter filter = GitLabInstanceEventsListEventsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
