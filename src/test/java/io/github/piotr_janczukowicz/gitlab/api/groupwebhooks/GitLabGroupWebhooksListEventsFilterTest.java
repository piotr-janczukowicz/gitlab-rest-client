package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWebhooksListEventsFilterTest {

    @Test
    void constructor_shouldCopyStatus_whenSourceChanges() {
        final List<GitLabGroupWebhooksListEventsStatus> source =
                new ArrayList<>(List.of(GitLabGroupWebhooksListEventsStatus.N_100));
        final GitLabGroupWebhooksListEventsFilter value = GitLabGroupWebhooksListEventsFilterBuilder.builder(
                        GitLabGroupWebhooksListEventsFilterBuilder.builder()
                                .status(List.of(GitLabGroupWebhooksListEventsStatus.N_100))
                                .build())
                .status(source)
                .build();

        source.clear();

        assertThat(value.status()).isEqualTo(List.of(GitLabGroupWebhooksListEventsStatus.N_100));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupWebhooksListEventsFilter filter = GitLabGroupWebhooksListEventsFilterBuilder.builder()
                .status(List.of(GitLabGroupWebhooksListEventsStatus.N_100))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("status", "100"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupWebhooksListEventsFilter filter = GitLabGroupWebhooksListEventsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
