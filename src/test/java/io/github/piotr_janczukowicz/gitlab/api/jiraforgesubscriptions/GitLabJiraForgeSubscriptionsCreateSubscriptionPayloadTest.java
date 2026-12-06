package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder builder =
                GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuse_whenNamespacePathIsTooLong() {
        final GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder builder =
                GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload())
                        .namespacePath("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNamespacePathHasTheMaximumLength() {
        final GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder builder =
                GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraForgeSubscriptionsCatalogFixtures.jiraForgeSubscriptionsCreateSubscriptionPayload())
                        .namespacePath("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
