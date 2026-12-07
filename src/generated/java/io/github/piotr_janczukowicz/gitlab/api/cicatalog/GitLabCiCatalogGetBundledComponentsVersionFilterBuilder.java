package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogGetBundledComponentsVersionFilterBuilder {

    private String serverFqdn;
    private String fullPath;
    private String semver;

    private GitLabCiCatalogGetBundledComponentsVersionFilterBuilder() {}

    public static GitLabCiCatalogGetBundledComponentsVersionFilterBuilder builder() {
        return new GitLabCiCatalogGetBundledComponentsVersionFilterBuilder();
    }

    public static GitLabCiCatalogGetBundledComponentsVersionFilterBuilder builder(final GitLabCiCatalogGetBundledComponentsVersionFilter from) {
        return new GitLabCiCatalogGetBundledComponentsVersionFilterBuilder()
                .serverFqdn(from.serverFqdn())
                .fullPath(from.fullPath())
                .semver(from.semver());
    }

    public GitLabCiCatalogGetBundledComponentsVersionFilterBuilder serverFqdn(final String serverFqdn) {
        this.serverFqdn = serverFqdn;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsVersionFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsVersionFilterBuilder semver(final String semver) {
        this.semver = semver;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsVersionFilter build() {
        return new GitLabCiCatalogGetBundledComponentsVersionFilter(serverFqdn, fullPath, semver);
    }
}
