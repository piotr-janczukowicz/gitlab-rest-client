package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAppleAppStorePayloadBuilder {

    private String appStoreIssuerId;
    private String appStoreKeyId;
    private String appStorePrivateKeyFileName;
    private String appStorePrivateKey;
    private Boolean appStoreProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAppleAppStorePayloadBuilder() {}

    public static GitLabProjectIntegrationsAppleAppStorePayloadBuilder builder() {
        return new GitLabProjectIntegrationsAppleAppStorePayloadBuilder();
    }

    public static GitLabProjectIntegrationsAppleAppStorePayloadBuilder builder(final GitLabProjectIntegrationsAppleAppStorePayload from) {
        return new GitLabProjectIntegrationsAppleAppStorePayloadBuilder()
                .appStoreIssuerId(from.appStoreIssuerId())
                .appStoreKeyId(from.appStoreKeyId())
                .appStorePrivateKeyFileName(from.appStorePrivateKeyFileName())
                .appStorePrivateKey(from.appStorePrivateKey())
                .appStoreProtectedRefs(from.appStoreProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder appStoreIssuerId(final String appStoreIssuerId) {
        this.appStoreIssuerId = appStoreIssuerId;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder appStoreKeyId(final String appStoreKeyId) {
        this.appStoreKeyId = appStoreKeyId;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder appStorePrivateKeyFileName(final String appStorePrivateKeyFileName) {
        this.appStorePrivateKeyFileName = appStorePrivateKeyFileName;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder appStorePrivateKey(final String appStorePrivateKey) {
        this.appStorePrivateKey = appStorePrivateKey;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder appStoreProtectedRefs(final Boolean appStoreProtectedRefs) {
        this.appStoreProtectedRefs = appStoreProtectedRefs;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStorePayload build() {
        return new GitLabProjectIntegrationsAppleAppStorePayload(appStoreIssuerId, appStoreKeyId, appStorePrivateKeyFileName, appStorePrivateKey, appStoreProtectedRefs, useInheritedSettings);
    }
}
