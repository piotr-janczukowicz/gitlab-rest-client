package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateManagedLicensePayloadBuilder {

    private String name;
    private GitLabProjectCreateManagedLicenseApprovalStatus approvalStatus;

    private GitLabProjectCreateManagedLicensePayloadBuilder() {}

    public static GitLabProjectCreateManagedLicensePayloadBuilder builder() {
        return new GitLabProjectCreateManagedLicensePayloadBuilder();
    }

    public static GitLabProjectCreateManagedLicensePayloadBuilder builder(final GitLabProjectCreateManagedLicensePayload from) {
        return new GitLabProjectCreateManagedLicensePayloadBuilder()
                .name(from.name())
                .approvalStatus(from.approvalStatus());
    }

    public GitLabProjectCreateManagedLicensePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateManagedLicensePayloadBuilder approvalStatus(final GitLabProjectCreateManagedLicenseApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        return this;
    }

    public GitLabProjectCreateManagedLicensePayload build() {
        return new GitLabProjectCreateManagedLicensePayload(name, approvalStatus);
    }
}
