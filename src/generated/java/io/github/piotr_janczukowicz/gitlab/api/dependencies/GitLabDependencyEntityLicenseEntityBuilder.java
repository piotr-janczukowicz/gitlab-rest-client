package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyEntityLicenseEntityBuilder {

    private String spdxIdentifier;
    private String name;
    private String url;

    private GitLabDependencyEntityLicenseEntityBuilder() {}

    public static GitLabDependencyEntityLicenseEntityBuilder builder() {
        return new GitLabDependencyEntityLicenseEntityBuilder();
    }

    public static GitLabDependencyEntityLicenseEntityBuilder builder(final GitLabDependencyEntityLicenseEntity from) {
        return new GitLabDependencyEntityLicenseEntityBuilder()
                .spdxIdentifier(from.spdxIdentifier())
                .name(from.name())
                .url(from.url());
    }

    public GitLabDependencyEntityLicenseEntityBuilder spdxIdentifier(final String spdxIdentifier) {
        this.spdxIdentifier = spdxIdentifier;
        return this;
    }

    public GitLabDependencyEntityLicenseEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDependencyEntityLicenseEntityBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabDependencyEntityLicenseEntity build() {
        return new GitLabDependencyEntityLicenseEntity(spdxIdentifier, name, url);
    }
}
