package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiCatalogBundledVersionBuilder {

    private String serverFqdn;
    private String fullPath;
    private String name;
    private String description;
    private String semver;
    private Instant releasedAt;
    private String readme;

    private GitLabCiCatalogBundledVersionBuilder() {}

    public static GitLabCiCatalogBundledVersionBuilder builder() {
        return new GitLabCiCatalogBundledVersionBuilder();
    }

    public static GitLabCiCatalogBundledVersionBuilder builder(final GitLabCiCatalogBundledVersion from) {
        return new GitLabCiCatalogBundledVersionBuilder()
                .serverFqdn(from.serverFqdn())
                .fullPath(from.fullPath())
                .name(from.name())
                .description(from.description())
                .semver(from.semver())
                .releasedAt(from.releasedAt())
                .readme(from.readme());
    }

    public GitLabCiCatalogBundledVersionBuilder serverFqdn(final String serverFqdn) {
        this.serverFqdn = serverFqdn;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder semver(final String semver) {
        this.semver = semver;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabCiCatalogBundledVersionBuilder readme(final String readme) {
        this.readme = readme;
        return this;
    }

    public GitLabCiCatalogBundledVersion build() {
        return new GitLabCiCatalogBundledVersion(serverFqdn, fullPath, name, description, semver, releasedAt, readme);
    }
}
