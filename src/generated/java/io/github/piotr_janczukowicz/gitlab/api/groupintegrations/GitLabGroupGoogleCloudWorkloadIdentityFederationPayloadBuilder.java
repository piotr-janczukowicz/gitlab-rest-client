package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder {

    private String workloadIdentityFederationProjectId;
    private String workloadIdentityFederationProjectNumber;
    private String workloadIdentityPoolId;
    private String workloadIdentityPoolProviderId;
    private Boolean useInheritedSettings;

    private GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder() {}

    public static GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder builder() {
        return new GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder();
    }

    public static GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder builder(final GitLabGroupGoogleCloudWorkloadIdentityFederationPayload from) {
        return new GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder()
                .workloadIdentityFederationProjectId(from.workloadIdentityFederationProjectId())
                .workloadIdentityFederationProjectNumber(from.workloadIdentityFederationProjectNumber())
                .workloadIdentityPoolId(from.workloadIdentityPoolId())
                .workloadIdentityPoolProviderId(from.workloadIdentityPoolProviderId())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectId(final String workloadIdentityFederationProjectId) {
        this.workloadIdentityFederationProjectId = workloadIdentityFederationProjectId;
        return this;
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectNumber(final String workloadIdentityFederationProjectNumber) {
        this.workloadIdentityFederationProjectNumber = workloadIdentityFederationProjectNumber;
        return this;
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolId(final String workloadIdentityPoolId) {
        this.workloadIdentityPoolId = workloadIdentityPoolId;
        return this;
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolProviderId(final String workloadIdentityPoolProviderId) {
        this.workloadIdentityPoolProviderId = workloadIdentityPoolProviderId;
        return this;
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupGoogleCloudWorkloadIdentityFederationPayload build() {
        return new GitLabGroupGoogleCloudWorkloadIdentityFederationPayload(workloadIdentityFederationProjectId, workloadIdentityFederationProjectNumber, workloadIdentityPoolId, workloadIdentityPoolProviderId, useInheritedSettings);
    }
}
