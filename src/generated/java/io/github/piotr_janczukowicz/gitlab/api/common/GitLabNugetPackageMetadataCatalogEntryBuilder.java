package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabNugetPackageMetadataCatalogEntryBuilder {

    private String atId;
    private List<GitLabNugetDependencyGroup> dependencyGroups;
    private String id;
    private String version;
    private String tags;
    private String packageContent;
    private String authors;
    private String description;
    private String summary;
    private String projectUrl;
    private String licenseUrl;
    private String iconUrl;
    private Instant published;

    private GitLabNugetPackageMetadataCatalogEntryBuilder() {}

    public static GitLabNugetPackageMetadataCatalogEntryBuilder builder() {
        return new GitLabNugetPackageMetadataCatalogEntryBuilder();
    }

    public static GitLabNugetPackageMetadataCatalogEntryBuilder builder(final GitLabNugetPackageMetadataCatalogEntry from) {
        return new GitLabNugetPackageMetadataCatalogEntryBuilder()
                .atId(from.atId())
                .dependencyGroups(from.dependencyGroups())
                .id(from.id())
                .version(from.version())
                .tags(from.tags())
                .packageContent(from.packageContent())
                .authors(from.authors())
                .description(from.description())
                .summary(from.summary())
                .projectUrl(from.projectUrl())
                .licenseUrl(from.licenseUrl())
                .iconUrl(from.iconUrl())
                .published(from.published());
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder dependencyGroups(final List<GitLabNugetDependencyGroup> dependencyGroups) {
        this.dependencyGroups = dependencyGroups;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder tags(final String tags) {
        this.tags = tags;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder packageContent(final String packageContent) {
        this.packageContent = packageContent;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder authors(final String authors) {
        this.authors = authors;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder iconUrl(final String iconUrl) {
        this.iconUrl = iconUrl;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntryBuilder published(final Instant published) {
        this.published = published;
        return this;
    }

    public GitLabNugetPackageMetadataCatalogEntry build() {
        return new GitLabNugetPackageMetadataCatalogEntry(atId, dependencyGroups, id, version, tags, packageContent, authors, description, summary, projectUrl, licenseUrl, iconUrl, published);
    }
}
