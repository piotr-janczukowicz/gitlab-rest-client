package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMobilePushSubscriptionsCreatePayload(
        String deviceToken,
        @Nullable GitLabMobilePushSubscriptionsCreatePlatform platform,
        @Nullable GitLabMobilePushSubscriptionsCreateApnsEnvironment apnsEnvironment,
        @Nullable String bundleId,
        @Nullable String deviceName,
        @Nullable String appVersion,
        @Nullable String locale,
        @Nullable GitLabMobilePushSubscriptionsCreatePayloadMode payloadMode,
        @Nullable GitLabMobilePushSubscriptionsCreateKind kind,
        @Nullable String contentKey) {
    public GitLabMobilePushSubscriptionsCreatePayload {
        requireNonNull(deviceToken, "deviceToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code deviceToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabMobilePushSubscriptionsCreatePayload[deviceToken=<redacted>, platform=" + platform
                + ", apnsEnvironment=" + apnsEnvironment + ", bundleId=" + bundleId + ", deviceName=" + deviceName
                + ", appVersion=" + appVersion + ", locale=" + locale + ", payloadMode=" + payloadMode + ", kind="
                + kind + ", contentKey=" + contentKey + "]";
    }
}
