package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWebhooksListEventsFilterTest {

    @Test
    void constructor_shouldCopyStatus_whenSourceChanges() {
        final List<GitLabProjectWebhooksListEventsStatus> source =
                new ArrayList<>(List.of(GitLabProjectWebhooksListEventsStatus.N_100));
        final GitLabProjectWebhooksListEventsFilter value = GitLabProjectWebhooksListEventsFilterBuilder.builder(
                        GitLabProjectWebhooksListEventsFilterBuilder.builder()
                                .status(List.of(GitLabProjectWebhooksListEventsStatus.N_100))
                                .build())
                .status(source)
                .build();

        source.clear();

        assertThat(value.status()).isEqualTo(List.of(GitLabProjectWebhooksListEventsStatus.N_100));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectWebhooksListEventsFilter filter = GitLabProjectWebhooksListEventsFilterBuilder.builder()
                .status(List.of(GitLabProjectWebhooksListEventsStatus.N_100))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("status", "100"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectWebhooksListEventsFilter filter = GitLabProjectWebhooksListEventsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
