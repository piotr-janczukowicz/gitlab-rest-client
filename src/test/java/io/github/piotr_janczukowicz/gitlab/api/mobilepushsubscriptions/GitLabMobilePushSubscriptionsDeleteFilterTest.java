package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMobilePushSubscriptionsDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenDeviceTokenIsNull() {
        final GitLabMobilePushSubscriptionsDeleteFilterBuilder builder =
                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder(
                                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                                        .deviceToken("device_token")
                                        .build())
                        .deviceToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deviceToken");
    }

    @Test
    void constructor_shouldRefuseBlank_whenDeviceTokenIsBlank() {
        final GitLabMobilePushSubscriptionsDeleteFilterBuilder builder =
                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder(
                                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                                        .deviceToken("device_token")
                                        .build())
                        .deviceToken(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("deviceToken");
    }

    @Test
    void toString_shouldMaskTheValue_whenDeviceTokenIsACredential() {
        final GitLabMobilePushSubscriptionsDeleteFilter value =
                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder(
                                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                                        .deviceToken("device_token")
                                        .build())
                        .deviceToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("deviceToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.deviceToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabMobilePushSubscriptionsDeleteFilter filter =
                GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                        .deviceToken("device_token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("device_token", "device_token"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabMobilePushSubscriptionsDeleteFilter filter =
                GitLabMobilePushSubscriptionsDeleteFilter.of("device_token");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("device_token", "device_token"));
    }
}
