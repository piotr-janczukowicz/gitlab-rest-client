package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersListExportsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabOfflineTransfersListExportsFilter filter = GitLabOfflineTransfersListExportsFilterBuilder.builder()
                .sort(GitLabOfflineTransfersListExportsSort.ASC)
                .status(GitLabOfflineTransfersListExportsStatus.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"), Map.entry("status", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabOfflineTransfersListExportsFilter filter = GitLabOfflineTransfersListExportsFilterBuilder.builder()
                .sort(GitLabOfflineTransfersListExportsSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabOfflineTransfersListExportsFilter filter = GitLabOfflineTransfersListExportsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
