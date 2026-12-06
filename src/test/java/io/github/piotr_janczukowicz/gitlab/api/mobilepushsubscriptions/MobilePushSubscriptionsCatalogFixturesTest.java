package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MobilePushSubscriptionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMobilePushSubscriptionIsCopied() {
        final GitLabMobilePushSubscription fixture = MobilePushSubscriptionsCatalogFixtures.mobilePushSubscription();

        assertThat(GitLabMobilePushSubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMobilePushSubscriptionsCreatePayloadIsCopied() {
        final GitLabMobilePushSubscriptionsCreatePayload fixture =
                MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload();

        assertThat(GitLabMobilePushSubscriptionsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMobilePushSubscriptionsDeleteFilterIsCopied() {
        final GitLabMobilePushSubscriptionsDeleteFilter fixture =
                MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsDeleteFilter();

        assertThat(GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
