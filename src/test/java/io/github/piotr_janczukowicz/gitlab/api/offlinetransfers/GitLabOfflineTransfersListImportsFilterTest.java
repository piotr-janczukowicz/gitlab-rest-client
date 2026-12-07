package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersListImportsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabOfflineTransfersListImportsFilter filter = GitLabOfflineTransfersListImportsFilterBuilder.builder()
                .sort(GitLabOfflineTransfersListImportsSort.ASC)
                .status(GitLabOfflineTransfersListImportsStatus.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"), Map.entry("status", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabOfflineTransfersListImportsFilter filter = GitLabOfflineTransfersListImportsFilterBuilder.builder()
                .sort(GitLabOfflineTransfersListImportsSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabOfflineTransfersListImportsFilter filter = GitLabOfflineTransfersListImportsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
