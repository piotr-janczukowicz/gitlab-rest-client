package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUpdateManagedLicensePayloadBuilder {

    private String name;
    private GitLabProjectUpdateManagedLicenseApprovalStatus approvalStatus;

    private GitLabProjectUpdateManagedLicensePayloadBuilder() {}

    public static GitLabProjectUpdateManagedLicensePayloadBuilder builder() {
        return new GitLabProjectUpdateManagedLicensePayloadBuilder();
    }

    public static GitLabProjectUpdateManagedLicensePayloadBuilder builder(final GitLabProjectUpdateManagedLicensePayload from) {
        return new GitLabProjectUpdateManagedLicensePayloadBuilder()
                .name(from.name())
                .approvalStatus(from.approvalStatus());
    }

    public GitLabProjectUpdateManagedLicensePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdateManagedLicensePayloadBuilder approvalStatus(final GitLabProjectUpdateManagedLicenseApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
        return this;
    }

    public GitLabProjectUpdateManagedLicensePayload build() {
        return new GitLabProjectUpdateManagedLicensePayload(name, approvalStatus);
    }
}
