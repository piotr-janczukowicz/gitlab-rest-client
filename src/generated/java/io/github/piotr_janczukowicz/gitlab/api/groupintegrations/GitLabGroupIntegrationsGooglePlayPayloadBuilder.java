package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsGooglePlayPayloadBuilder {

    private String packageName;
    private String serviceAccountKeyFileName;
    private String serviceAccountKey;
    private Boolean googlePlayProtectedRefs;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsGooglePlayPayloadBuilder() {}

    public static GitLabGroupIntegrationsGooglePlayPayloadBuilder builder() {
        return new GitLabGroupIntegrationsGooglePlayPayloadBuilder();
    }

    public static GitLabGroupIntegrationsGooglePlayPayloadBuilder builder(final GitLabGroupIntegrationsGooglePlayPayload from) {
        return new GitLabGroupIntegrationsGooglePlayPayloadBuilder()
                .packageName(from.packageName())
                .serviceAccountKeyFileName(from.serviceAccountKeyFileName())
                .serviceAccountKey(from.serviceAccountKey())
                .googlePlayProtectedRefs(from.googlePlayProtectedRefs())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsGooglePlayPayloadBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabGroupIntegrationsGooglePlayPayloadBuilder serviceAccountKeyFileName(final String serviceAccountKeyFileName) {
        this.serviceAccountKeyFileName = serviceAccountKeyFileName;
        return this;
    }

    public GitLabGroupIntegrationsGooglePlayPayloadBuilder serviceAccountKey(final String serviceAccountKey) {
        this.serviceAccountKey = serviceAccountKey;
        return this;
    }

    public GitLabGroupIntegrationsGooglePlayPayloadBuilder googlePlayProtectedRefs(final Boolean googlePlayProtectedRefs) {
        this.googlePlayProtectedRefs = googlePlayProtectedRefs;
        return this;
    }

    public GitLabGroupIntegrationsGooglePlayPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsGooglePlayPayload build() {
        return new GitLabGroupIntegrationsGooglePlayPayload(packageName, serviceAccountKeyFileName, serviceAccountKey, googlePlayProtectedRefs, useInheritedSettings);
    }
}
