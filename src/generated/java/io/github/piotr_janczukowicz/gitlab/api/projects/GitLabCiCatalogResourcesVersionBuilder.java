package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiCatalogResourcesVersionBuilder {

    private String catalogUrl;

    private GitLabCiCatalogResourcesVersionBuilder() {}

    public static GitLabCiCatalogResourcesVersionBuilder builder() {
        return new GitLabCiCatalogResourcesVersionBuilder();
    }

    public static GitLabCiCatalogResourcesVersionBuilder builder(final GitLabCiCatalogResourcesVersion from) {
        return new GitLabCiCatalogResourcesVersionBuilder()
                .catalogUrl(from.catalogUrl());
    }

    public GitLabCiCatalogResourcesVersionBuilder catalogUrl(final String catalogUrl) {
        this.catalogUrl = catalogUrl;
        return this;
    }

    public GitLabCiCatalogResourcesVersion build() {
        return new GitLabCiCatalogResourcesVersion(catalogUrl);
    }
}
