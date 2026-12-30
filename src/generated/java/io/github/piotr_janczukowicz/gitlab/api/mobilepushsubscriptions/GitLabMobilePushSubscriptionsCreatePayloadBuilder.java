package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMobilePushSubscriptionsCreatePayloadBuilder {

    private String deviceToken;
    private GitLabMobilePushSubscriptionsCreatePlatform platform;
    private GitLabMobilePushSubscriptionsCreateApnsEnvironment apnsEnvironment;
    private String bundleId;
    private String deviceName;
    private String appVersion;
    private String locale;
    private GitLabMobilePushSubscriptionsCreatePayloadMode payloadMode;
    private GitLabMobilePushSubscriptionsCreateKind kind;
    private String contentKey;

    private GitLabMobilePushSubscriptionsCreatePayloadBuilder() {}

    public static GitLabMobilePushSubscriptionsCreatePayloadBuilder builder() {
        return new GitLabMobilePushSubscriptionsCreatePayloadBuilder();
    }

    public static GitLabMobilePushSubscriptionsCreatePayloadBuilder builder(final GitLabMobilePushSubscriptionsCreatePayload from) {
        return new GitLabMobilePushSubscriptionsCreatePayloadBuilder()
                .deviceToken(from.deviceToken())
                .platform(from.platform())
                .apnsEnvironment(from.apnsEnvironment())
                .bundleId(from.bundleId())
                .deviceName(from.deviceName())
                .appVersion(from.appVersion())
                .locale(from.locale())
                .payloadMode(from.payloadMode())
                .kind(from.kind())
                .contentKey(from.contentKey());
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder deviceToken(final String deviceToken) {
        this.deviceToken = deviceToken;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder platform(final GitLabMobilePushSubscriptionsCreatePlatform platform) {
        this.platform = platform;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder apnsEnvironment(final GitLabMobilePushSubscriptionsCreateApnsEnvironment apnsEnvironment) {
        this.apnsEnvironment = apnsEnvironment;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder bundleId(final String bundleId) {
        this.bundleId = bundleId;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder deviceName(final String deviceName) {
        this.deviceName = deviceName;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder appVersion(final String appVersion) {
        this.appVersion = appVersion;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder locale(final String locale) {
        this.locale = locale;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder payloadMode(final GitLabMobilePushSubscriptionsCreatePayloadMode payloadMode) {
        this.payloadMode = payloadMode;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder kind(final GitLabMobilePushSubscriptionsCreateKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayloadBuilder contentKey(final String contentKey) {
        this.contentKey = contentKey;
        return this;
    }

    public GitLabMobilePushSubscriptionsCreatePayload build() {
        return new GitLabMobilePushSubscriptionsCreatePayload(deviceToken, platform, apnsEnvironment, bundleId, deviceName, appVersion, locale, payloadMode, kind, contentKey);
    }
}
