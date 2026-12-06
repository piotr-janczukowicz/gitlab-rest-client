package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupAndProjectMigrationByDirectTransferListFilter filter =
                GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder.builder()
                        .sort(GitLabGroupAndProjectMigrationByDirectTransferListSort.ASC)
                        .status(GitLabGroupAndProjectMigrationByDirectTransferListStatus.CREATED)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"), Map.entry("status", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupAndProjectMigrationByDirectTransferListFilter filter =
                GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder.builder()
                        .sort(GitLabGroupAndProjectMigrationByDirectTransferListSort.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupAndProjectMigrationByDirectTransferListFilter filter =
                GitLabGroupAndProjectMigrationByDirectTransferListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
