package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder {

    private String workloadIdentityFederationProjectId;
    private String workloadIdentityFederationProjectNumber;
    private String workloadIdentityPoolId;
    private String workloadIdentityPoolProviderId;
    private Boolean useInheritedSettings;

    private GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder() {}

    public static GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder builder() {
        return new GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder();
    }

    public static GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder builder(final GitLabProjectGoogleCloudWorkloadIdentityFederationPayload from) {
        return new GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder()
                .workloadIdentityFederationProjectId(from.workloadIdentityFederationProjectId())
                .workloadIdentityFederationProjectNumber(from.workloadIdentityFederationProjectNumber())
                .workloadIdentityPoolId(from.workloadIdentityPoolId())
                .workloadIdentityPoolProviderId(from.workloadIdentityPoolProviderId())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectId(final String workloadIdentityFederationProjectId) {
        this.workloadIdentityFederationProjectId = workloadIdentityFederationProjectId;
        return this;
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityFederationProjectNumber(final String workloadIdentityFederationProjectNumber) {
        this.workloadIdentityFederationProjectNumber = workloadIdentityFederationProjectNumber;
        return this;
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolId(final String workloadIdentityPoolId) {
        this.workloadIdentityPoolId = workloadIdentityPoolId;
        return this;
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder workloadIdentityPoolProviderId(final String workloadIdentityPoolProviderId) {
        this.workloadIdentityPoolProviderId = workloadIdentityPoolProviderId;
        return this;
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectGoogleCloudWorkloadIdentityFederationPayload build() {
        return new GitLabProjectGoogleCloudWorkloadIdentityFederationPayload(workloadIdentityFederationProjectId, workloadIdentityFederationProjectNumber, workloadIdentityPoolId, workloadIdentityPoolProviderId, useInheritedSettings);
    }
}
