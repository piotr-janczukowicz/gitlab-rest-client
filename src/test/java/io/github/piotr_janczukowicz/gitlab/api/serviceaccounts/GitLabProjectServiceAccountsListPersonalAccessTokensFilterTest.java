package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectServiceAccountsListPersonalAccessTokensFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectServiceAccountsListPersonalAccessTokensFilter filter =
                GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder.builder()
                        .revoked(true)
                        .state(GitLabProjectServiceAccountsListPersonalAccessTokensState.ALL)
                        .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .expiresBefore(LocalDate.parse("2026-01-01"))
                        .expiresAfter(LocalDate.parse("2026-01-01"))
                        .search("search")
                        .sort("sort")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("revoked", "true"),
                        Map.entry("state", "all"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("last_used_before", "2026-01-01T00:00:00Z"),
                        Map.entry("last_used_after", "2026-01-01T00:00:00Z"),
                        Map.entry("expires_before", "2026-01-01"),
                        Map.entry("expires_after", "2026-01-01"),
                        Map.entry("search", "search"),
                        Map.entry("sort", "sort"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectServiceAccountsListPersonalAccessTokensFilter filter =
                GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder.builder()
                        .revoked(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("revoked", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectServiceAccountsListPersonalAccessTokensFilter filter =
                GitLabProjectServiceAccountsListPersonalAccessTokensFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
