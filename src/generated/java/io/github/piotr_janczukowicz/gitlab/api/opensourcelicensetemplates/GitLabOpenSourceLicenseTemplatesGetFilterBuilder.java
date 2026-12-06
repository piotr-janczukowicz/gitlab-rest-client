package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOpenSourceLicenseTemplatesGetFilterBuilder {

    private String project;
    private String fullname;

    private GitLabOpenSourceLicenseTemplatesGetFilterBuilder() {}

    public static GitLabOpenSourceLicenseTemplatesGetFilterBuilder builder() {
        return new GitLabOpenSourceLicenseTemplatesGetFilterBuilder();
    }

    public static GitLabOpenSourceLicenseTemplatesGetFilterBuilder builder(final GitLabOpenSourceLicenseTemplatesGetFilter from) {
        return new GitLabOpenSourceLicenseTemplatesGetFilterBuilder()
                .project(from.project())
                .fullname(from.fullname());
    }

    public GitLabOpenSourceLicenseTemplatesGetFilterBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabOpenSourceLicenseTemplatesGetFilterBuilder fullname(final String fullname) {
        this.fullname = fullname;
        return this;
    }

    public GitLabOpenSourceLicenseTemplatesGetFilter build() {
        return new GitLabOpenSourceLicenseTemplatesGetFilter(project, fullname);
    }
}
