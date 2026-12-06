package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetSearchResultBuilder {

    private String atType;
    private String id;
    private String title;
    private Integer totalDownloads;
    private Boolean verified;
    private String version;
    private List<GitLabNugetSearchResultVersion> versions;
    private String tags;
    private String authors;
    private String description;
    private String summary;
    private String projectUrl;
    private String licenseUrl;
    private String iconUrl;

    private GitLabNugetSearchResultBuilder() {}

    public static GitLabNugetSearchResultBuilder builder() {
        return new GitLabNugetSearchResultBuilder();
    }

    public static GitLabNugetSearchResultBuilder builder(final GitLabNugetSearchResult from) {
        return new GitLabNugetSearchResultBuilder()
                .atType(from.atType())
                .id(from.id())
                .title(from.title())
                .totalDownloads(from.totalDownloads())
                .verified(from.verified())
                .version(from.version())
                .versions(from.versions())
                .tags(from.tags())
                .authors(from.authors())
                .description(from.description())
                .summary(from.summary())
                .projectUrl(from.projectUrl())
                .licenseUrl(from.licenseUrl())
                .iconUrl(from.iconUrl());
    }

    public GitLabNugetSearchResultBuilder atType(final String atType) {
        this.atType = atType;
        return this;
    }

    public GitLabNugetSearchResultBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNugetSearchResultBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabNugetSearchResultBuilder totalDownloads(final Integer totalDownloads) {
        this.totalDownloads = totalDownloads;
        return this;
    }

    public GitLabNugetSearchResultBuilder verified(final Boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitLabNugetSearchResultBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabNugetSearchResultBuilder versions(final List<GitLabNugetSearchResultVersion> versions) {
        this.versions = versions;
        return this;
    }

    public GitLabNugetSearchResultBuilder tags(final String tags) {
        this.tags = tags;
        return this;
    }

    public GitLabNugetSearchResultBuilder authors(final String authors) {
        this.authors = authors;
        return this;
    }

    public GitLabNugetSearchResultBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabNugetSearchResultBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabNugetSearchResultBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitLabNugetSearchResultBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabNugetSearchResultBuilder iconUrl(final String iconUrl) {
        this.iconUrl = iconUrl;
        return this;
    }

    public GitLabNugetSearchResult build() {
        return new GitLabNugetSearchResult(atType, id, title, totalDownloads, verified, version, versions, tags, authors, description, summary, projectUrl, licenseUrl, iconUrl);
    }
}
