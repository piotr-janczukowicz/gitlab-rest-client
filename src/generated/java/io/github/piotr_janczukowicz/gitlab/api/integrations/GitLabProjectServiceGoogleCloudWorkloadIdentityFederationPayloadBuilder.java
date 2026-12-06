package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder {

    private String workloadIdentityFederationProjectId;
    private String workloadIdentityFederationProjectNumber;
    private String workloadIdentityPoolId;
    private String workloadIdentityPoolProviderId;
    private Boolean useInheritedSettings;

    private GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder() {}

    public static GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder builder() {
        return new GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder();
    }

    public static GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder builder(final GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload from) {
        return new GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder()
                .workloadIdentityFederationProjectId(from.workloadIdentityFederationProjectId())
                .workloadIdentityFederationProjectNumber(from.workloadIdentityFederationProjectNumber())
                .workloadIdentityPoolId(from.workloadIdentityPoolId())
                .workloadIdentityPoolProviderId(from.workloadIdentityPoolProviderId())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectId(final String workloadIdentityFederationProjectId) {
        this.workloadIdentityFederationProjectId = workloadIdentityFederationProjectId;
        return this;
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectNumber(final String workloadIdentityFederationProjectNumber) {
        this.workloadIdentityFederationProjectNumber = workloadIdentityFederationProjectNumber;
        return this;
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolId(final String workloadIdentityPoolId) {
        this.workloadIdentityPoolId = workloadIdentityPoolId;
        return this;
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolProviderId(final String workloadIdentityPoolProviderId) {
        this.workloadIdentityPoolProviderId = workloadIdentityPoolProviderId;
        return this;
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload build() {
        return new GitLabProjectServiceGoogleCloudWorkloadIdentityFederationPayload(workloadIdentityFederationProjectId, workloadIdentityFederationProjectNumber, workloadIdentityPoolId, workloadIdentityPoolProviderId, useInheritedSettings);
    }
}
