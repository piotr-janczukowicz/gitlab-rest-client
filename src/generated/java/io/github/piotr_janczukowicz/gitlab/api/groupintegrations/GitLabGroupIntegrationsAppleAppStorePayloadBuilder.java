package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsAppleAppStorePayloadBuilder {

    private String appStoreIssuerId;
    private String appStoreKeyId;
    private String appStorePrivateKeyFileName;
    private String appStorePrivateKey;
    private Boolean appStoreProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsAppleAppStorePayloadBuilder() {}

    public static GitLabGroupIntegrationsAppleAppStorePayloadBuilder builder() {
        return new GitLabGroupIntegrationsAppleAppStorePayloadBuilder();
    }

    public static GitLabGroupIntegrationsAppleAppStorePayloadBuilder builder(final GitLabGroupIntegrationsAppleAppStorePayload from) {
        return new GitLabGroupIntegrationsAppleAppStorePayloadBuilder()
                .appStoreIssuerId(from.appStoreIssuerId())
                .appStoreKeyId(from.appStoreKeyId())
                .appStorePrivateKeyFileName(from.appStorePrivateKeyFileName())
                .appStorePrivateKey(from.appStorePrivateKey())
                .appStoreProtectedRefs(from.appStoreProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder appStoreIssuerId(final String appStoreIssuerId) {
        this.appStoreIssuerId = appStoreIssuerId;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder appStoreKeyId(final String appStoreKeyId) {
        this.appStoreKeyId = appStoreKeyId;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder appStorePrivateKeyFileName(final String appStorePrivateKeyFileName) {
        this.appStorePrivateKeyFileName = appStorePrivateKeyFileName;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder appStorePrivateKey(final String appStorePrivateKey) {
        this.appStorePrivateKey = appStorePrivateKey;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder appStoreProtectedRefs(final Boolean appStoreProtectedRefs) {
        this.appStoreProtectedRefs = appStoreProtectedRefs;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsAppleAppStorePayload build() {
        return new GitLabGroupIntegrationsAppleAppStorePayload(appStoreIssuerId, appStoreKeyId, appStorePrivateKeyFileName, appStorePrivateKey, appStoreProtectedRefs, useInheritedSettings);
    }
}
