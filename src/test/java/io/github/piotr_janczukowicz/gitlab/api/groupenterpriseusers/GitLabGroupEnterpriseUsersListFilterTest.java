package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEnterpriseUsersListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupEnterpriseUsersListFilter filter = GitLabGroupEnterpriseUsersListFilterBuilder.builder()
                .username("username")
                .search("search")
                .active(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .twoFactor("two_factor")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("username", "username"),
                        Map.entry("search", "search"),
                        Map.entry("active", "true"),
                        Map.entry("blocked", "true"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"),
                        Map.entry("two_factor", "two_factor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupEnterpriseUsersListFilter filter = GitLabGroupEnterpriseUsersListFilterBuilder.builder()
                .username("username")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("username", "username"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupEnterpriseUsersListFilter filter = GitLabGroupEnterpriseUsersListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
