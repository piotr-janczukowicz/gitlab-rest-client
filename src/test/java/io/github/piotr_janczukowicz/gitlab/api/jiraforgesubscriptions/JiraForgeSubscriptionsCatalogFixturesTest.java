package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JiraForgeSubscriptionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenJiraConnectGroupEntityIsCopied() {
        final GitLabJiraConnectGroupEntity fixture = JiraForgeSubscriptionsCatalogFixtures.jiraConnectGroupEntity();

        assertThat(GitLabJiraConnectGroupEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraConnectSubscriptionEntityIsCopied() {
        final GitLabJiraConnectSubscriptionEntity fixture =
                JiraForgeSubscriptionsCatalogFixtures.jiraConnectSubscriptionEntity();

        assertThat(GitLabJiraConnectSubscriptionEntityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraForgeSubscriptionsIsCopied() {
        final GitLabJiraForgeSubscriptions fixture = JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptions();

        assertThat(GitLabJiraForgeSubscriptionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenJiraForgeSubscriptionsCreateSubscriptionPayloadIsCopied() {
        final GitLabJiraForgeSubscriptionsCreateSubscriptionPayload fixture =
                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload();

        assertThat(GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
