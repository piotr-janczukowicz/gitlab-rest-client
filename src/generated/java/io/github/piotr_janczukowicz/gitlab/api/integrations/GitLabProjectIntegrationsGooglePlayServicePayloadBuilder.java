package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGooglePlayServicePayloadBuilder {

    private String packageName;
    private String serviceAccountKeyFileName;
    private String serviceAccountKey;
    private Boolean googlePlayProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGooglePlayServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsGooglePlayServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsGooglePlayServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsGooglePlayServicePayloadBuilder builder(final GitLabProjectIntegrationsGooglePlayServicePayload from) {
        return new GitLabProjectIntegrationsGooglePlayServicePayloadBuilder()
                .packageName(from.packageName())
                .serviceAccountKeyFileName(from.serviceAccountKeyFileName())
                .serviceAccountKey(from.serviceAccountKey())
                .googlePlayProtectedRefs(from.googlePlayProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGooglePlayServicePayloadBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayServicePayloadBuilder serviceAccountKeyFileName(final String serviceAccountKeyFileName) {
        this.serviceAccountKeyFileName = serviceAccountKeyFileName;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayServicePayloadBuilder serviceAccountKey(final String serviceAccountKey) {
        this.serviceAccountKey = serviceAccountKey;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayServicePayloadBuilder googlePlayProtectedRefs(final Boolean googlePlayProtectedRefs) {
        this.googlePlayProtectedRefs = googlePlayProtectedRefs;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayServicePayload build() {
        return new GitLabProjectIntegrationsGooglePlayServicePayload(packageName, serviceAccountKeyFileName, serviceAccountKey, googlePlayProtectedRefs, useInheritedSettings);
    }
}
