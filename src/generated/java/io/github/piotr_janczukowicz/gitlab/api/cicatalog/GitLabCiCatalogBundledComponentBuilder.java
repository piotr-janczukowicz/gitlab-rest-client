package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogBundledComponentBuilder {

    private String serverFqdn;
    private String fullPath;
    private String semver;
    private String name;
    private String fileSha256;

    private GitLabCiCatalogBundledComponentBuilder() {}

    public static GitLabCiCatalogBundledComponentBuilder builder() {
        return new GitLabCiCatalogBundledComponentBuilder();
    }

    public static GitLabCiCatalogBundledComponentBuilder builder(final GitLabCiCatalogBundledComponent from) {
        return new GitLabCiCatalogBundledComponentBuilder()
                .serverFqdn(from.serverFqdn())
                .fullPath(from.fullPath())
                .semver(from.semver())
                .name(from.name())
                .fileSha256(from.fileSha256());
    }

    public GitLabCiCatalogBundledComponentBuilder serverFqdn(final String serverFqdn) {
        this.serverFqdn = serverFqdn;
        return this;
    }

    public GitLabCiCatalogBundledComponentBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCiCatalogBundledComponentBuilder semver(final String semver) {
        this.semver = semver;
        return this;
    }

    public GitLabCiCatalogBundledComponentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogBundledComponentBuilder fileSha256(final String fileSha256) {
        this.fileSha256 = fileSha256;
        return this;
    }

    public GitLabCiCatalogBundledComponent build() {
        return new GitLabCiCatalogBundledComponent(serverFqdn, fullPath, semver, name, fileSha256);
    }
}
