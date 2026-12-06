package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDeleteManageResourceAccessTokenFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupDeleteManageResourceAccessTokenFilter filter =
                GitLabGroupDeleteManageResourceAccessTokenFilterBuilder.builder()
                        .expiresAt(LocalDate.parse("2026-01-01"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("expires_at", "2026-01-01"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupDeleteManageResourceAccessTokenFilter filter =
                GitLabGroupDeleteManageResourceAccessTokenFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
