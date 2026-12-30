package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import java.time.Instant;

public final class MobilePushSubscriptionsCatalogFixtures {

    private MobilePushSubscriptionsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMobilePushSubscription mobilePushSubscription() {
        return GitLabMobilePushSubscriptionBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .contentKey(GitLabMobilePushSubscriptionContentKey.MISSING)
                .build();
    }

    public static GitLabMobilePushSubscriptionsCreatePayload mobilePushSubscriptionsCreatePayload() {
        return GitLabMobilePushSubscriptionsCreatePayloadBuilder.builder()
                .deviceToken("device_token")
                .platform(GitLabMobilePushSubscriptionsCreatePlatform.IOS)
                .apnsEnvironment(GitLabMobilePushSubscriptionsCreateApnsEnvironment.PRODUCTION)
                .bundleId("bundle_id")
                .deviceName("device_name")
                .appVersion("app_version")
                .locale("locale")
                .payloadMode(GitLabMobilePushSubscriptionsCreatePayloadMode.FULL)
                .kind(GitLabMobilePushSubscriptionsCreateKind.ALERT)
                .contentKey("content_key")
                .build();
    }

    public static GitLabMobilePushSubscriptionsDeleteFilter mobilePushSubscriptionsDeleteFilter() {
        return GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                .deviceToken("device_token")
                .build();
    }
}
