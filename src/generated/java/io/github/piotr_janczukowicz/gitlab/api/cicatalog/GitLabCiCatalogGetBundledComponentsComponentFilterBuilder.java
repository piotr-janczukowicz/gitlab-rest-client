package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogGetBundledComponentsComponentFilterBuilder {

    private String serverFqdn;
    private String fullPath;
    private String semver;
    private String name;

    private GitLabCiCatalogGetBundledComponentsComponentFilterBuilder() {}

    public static GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder() {
        return new GitLabCiCatalogGetBundledComponentsComponentFilterBuilder();
    }

    public static GitLabCiCatalogGetBundledComponentsComponentFilterBuilder builder(final GitLabCiCatalogGetBundledComponentsComponentFilter from) {
        return new GitLabCiCatalogGetBundledComponentsComponentFilterBuilder()
                .serverFqdn(from.serverFqdn())
                .fullPath(from.fullPath())
                .semver(from.semver())
                .name(from.name());
    }

    public GitLabCiCatalogGetBundledComponentsComponentFilterBuilder serverFqdn(final String serverFqdn) {
        this.serverFqdn = serverFqdn;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsComponentFilterBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsComponentFilterBuilder semver(final String semver) {
        this.semver = semver;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsComponentFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogGetBundledComponentsComponentFilter build() {
        return new GitLabCiCatalogGetBundledComponentsComponentFilter(serverFqdn, fullPath, semver, name);
    }
}
