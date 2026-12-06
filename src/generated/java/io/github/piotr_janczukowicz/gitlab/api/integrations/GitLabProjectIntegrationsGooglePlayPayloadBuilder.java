package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsGooglePlayPayloadBuilder {

    private String packageName;
    private String serviceAccountKeyFileName;
    private String serviceAccountKey;
    private Boolean googlePlayProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsGooglePlayPayloadBuilder() {}

    public static GitLabProjectIntegrationsGooglePlayPayloadBuilder builder() {
        return new GitLabProjectIntegrationsGooglePlayPayloadBuilder();
    }

    public static GitLabProjectIntegrationsGooglePlayPayloadBuilder builder(final GitLabProjectIntegrationsGooglePlayPayload from) {
        return new GitLabProjectIntegrationsGooglePlayPayloadBuilder()
                .packageName(from.packageName())
                .serviceAccountKeyFileName(from.serviceAccountKeyFileName())
                .serviceAccountKey(from.serviceAccountKey())
                .googlePlayProtectedRefs(from.googlePlayProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsGooglePlayPayloadBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayPayloadBuilder serviceAccountKeyFileName(final String serviceAccountKeyFileName) {
        this.serviceAccountKeyFileName = serviceAccountKeyFileName;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayPayloadBuilder serviceAccountKey(final String serviceAccountKey) {
        this.serviceAccountKey = serviceAccountKey;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayPayloadBuilder googlePlayProtectedRefs(final Boolean googlePlayProtectedRefs) {
        this.googlePlayProtectedRefs = googlePlayProtectedRefs;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsGooglePlayPayload build() {
        return new GitLabProjectIntegrationsGooglePlayPayload(packageName, serviceAccountKeyFileName, serviceAccountKey, googlePlayProtectedRefs, useInheritedSettings);
    }
}
