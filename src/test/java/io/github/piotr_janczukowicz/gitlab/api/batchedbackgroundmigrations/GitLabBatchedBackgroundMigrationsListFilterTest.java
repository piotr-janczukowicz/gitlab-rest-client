package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBatchedBackgroundMigrationsListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabBatchedBackgroundMigrationsListFilter filter =
                GitLabBatchedBackgroundMigrationsListFilterBuilder.builder()
                        .database(GitLabBatchedBackgroundMigrationsListDatabase.MAIN)
                        .jobClassName("job_class_name")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("database", "main"), Map.entry("job_class_name", "job_class_name"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabBatchedBackgroundMigrationsListFilter filter =
                GitLabBatchedBackgroundMigrationsListFilterBuilder.builder()
                        .database(GitLabBatchedBackgroundMigrationsListDatabase.MAIN)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("database", "main"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabBatchedBackgroundMigrationsListFilter filter = GitLabBatchedBackgroundMigrationsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
