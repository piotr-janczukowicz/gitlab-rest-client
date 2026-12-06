package io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenJwtIsNull() {
        final GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder builder =
                GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraConnectSubscriptionsCatalogFixtures
                                        .jiraConnectSubscriptionsCreateSubscriptionPayload())
                        .jwt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jwt");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder builder =
                GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraConnectSubscriptionsCatalogFixtures
                                        .jiraConnectSubscriptionsCreateSubscriptionPayload())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toString_shouldMaskTheValue_whenJwtIsACredential() {
        final GitLabJiraConnectSubscriptionsCreateSubscriptionPayload value =
                GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder.builder(
                                JiraConnectSubscriptionsCatalogFixtures
                                        .jiraConnectSubscriptionsCreateSubscriptionPayload())
                        .jwt("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("jwt=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.jwt()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
