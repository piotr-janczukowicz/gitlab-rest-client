package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabCiCatalogBundledComponentContentBuilder {

    private String serverFqdn;
    private String fullPath;
    private String semver;
    private String name;
    private String fileSha256;
    private Map<String, Object> spec;
    private String content;

    private GitLabCiCatalogBundledComponentContentBuilder() {}

    public static GitLabCiCatalogBundledComponentContentBuilder builder() {
        return new GitLabCiCatalogBundledComponentContentBuilder();
    }

    public static GitLabCiCatalogBundledComponentContentBuilder builder(final GitLabCiCatalogBundledComponentContent from) {
        return new GitLabCiCatalogBundledComponentContentBuilder()
                .serverFqdn(from.serverFqdn())
                .fullPath(from.fullPath())
                .semver(from.semver())
                .name(from.name())
                .fileSha256(from.fileSha256())
                .spec(from.spec())
                .content(from.content());
    }

    public GitLabCiCatalogBundledComponentContentBuilder serverFqdn(final String serverFqdn) {
        this.serverFqdn = serverFqdn;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder semver(final String semver) {
        this.semver = semver;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder fileSha256(final String fileSha256) {
        this.fileSha256 = fileSha256;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder spec(final Map<String, Object> spec) {
        this.spec = spec;
        return this;
    }

    public GitLabCiCatalogBundledComponentContentBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCiCatalogBundledComponentContent build() {
        return new GitLabCiCatalogBundledComponentContent(serverFqdn, fullPath, semver, name, fileSha256, spec, content);
    }
}
