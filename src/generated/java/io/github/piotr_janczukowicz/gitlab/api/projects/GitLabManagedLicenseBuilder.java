package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabManagedLicenseBuilder {

    private Long id;
    private String name;
    private String approvalStatus;

    private GitLabManagedLicenseBuilder() {}

    public static GitLabManagedLicenseBuilder builder() {
        return new GitLabManagedLicenseBuilder();
    }

    public static GitLabManagedLicenseBuilder builder(final GitLabManagedLicense from) {
        return new GitLabManagedLicenseBuilder()
                .id(from.id())
                .name(from.name())
                .approvalStatus(from.approvalStatus());
    }

    public GitLabManagedLicenseBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabManagedLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabManagedLicenseBuilder approvalStatus(final String approvalStatus) {
        this.approvalStatus = approvalStatus;
        return this;
    }

    public GitLabManagedLicense build() {
        return new GitLabManagedLicense(id, name, approvalStatus);
    }
}
