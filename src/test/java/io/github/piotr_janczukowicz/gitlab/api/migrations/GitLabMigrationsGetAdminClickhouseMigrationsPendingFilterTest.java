package io.github.piotr_janczukowicz.gitlab.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter filter =
                GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder.builder()
                        .database(GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase.MAIN)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("database", "main"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter filter =
                GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
