package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder {

    private String appStoreIssuerId;
    private String appStoreKeyId;
    private String appStorePrivateKeyFileName;
    private String appStorePrivateKey;
    private Boolean appStoreProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder builder(final GitLabProjectIntegrationsAppleAppStoreServicePayload from) {
        return new GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder()
                .appStoreIssuerId(from.appStoreIssuerId())
                .appStoreKeyId(from.appStoreKeyId())
                .appStorePrivateKeyFileName(from.appStorePrivateKeyFileName())
                .appStorePrivateKey(from.appStorePrivateKey())
                .appStoreProtectedRefs(from.appStoreProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder appStoreIssuerId(final String appStoreIssuerId) {
        this.appStoreIssuerId = appStoreIssuerId;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder appStoreKeyId(final String appStoreKeyId) {
        this.appStoreKeyId = appStoreKeyId;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder appStorePrivateKeyFileName(final String appStorePrivateKeyFileName) {
        this.appStorePrivateKeyFileName = appStorePrivateKeyFileName;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder appStorePrivateKey(final String appStorePrivateKey) {
        this.appStorePrivateKey = appStorePrivateKey;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder appStoreProtectedRefs(final Boolean appStoreProtectedRefs) {
        this.appStoreProtectedRefs = appStoreProtectedRefs;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsAppleAppStoreServicePayload build() {
        return new GitLabProjectIntegrationsAppleAppStoreServicePayload(appStoreIssuerId, appStoreKeyId, appStorePrivateKeyFileName, appStorePrivateKey, appStoreProtectedRefs, useInheritedSettings);
    }
}
