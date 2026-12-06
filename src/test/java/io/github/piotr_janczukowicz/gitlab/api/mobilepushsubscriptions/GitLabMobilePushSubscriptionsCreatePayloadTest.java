package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMobilePushSubscriptionsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDeviceTokenIsNull() {
        final GitLabMobilePushSubscriptionsCreatePayloadBuilder builder =
                GitLabMobilePushSubscriptionsCreatePayloadBuilder.builder(
                                MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload())
                        .deviceToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deviceToken");
    }

    @Test
    void toString_shouldMaskTheValue_whenDeviceTokenIsACredential() {
        final GitLabMobilePushSubscriptionsCreatePayload value =
                GitLabMobilePushSubscriptionsCreatePayloadBuilder.builder(
                                MobilePushSubscriptionsCatalogFixtures.mobilePushSubscriptionsCreatePayload())
                        .deviceToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("deviceToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.deviceToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
