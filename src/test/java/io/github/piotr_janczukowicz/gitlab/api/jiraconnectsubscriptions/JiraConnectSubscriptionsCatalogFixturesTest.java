package io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JiraConnectSubscriptionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenJiraConnectSubscriptionsCreateSubscriptionPayloadIsCopied() {
        final GitLabJiraConnectSubscriptionsCreateSubscriptionPayload fixture =
                JiraConnectSubscriptionsCatalogFixtures.jiraConnectSubscriptionsCreateSubscriptionPayload();

        assertThat(GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
