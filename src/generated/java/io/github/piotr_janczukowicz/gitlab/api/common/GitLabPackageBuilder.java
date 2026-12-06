package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabPackageBuilder {

    private Long id;
    private String name;
    private String conanPackageName;
    private String version;
    private GitLabPackageType packageType;
    private String status;
    private GitLabPackageLinks links;
    private Instant createdAt;
    private Instant lastDownloadedAt;
    private Long creatorId;
    private Long projectId;
    private String projectPath;
    private List<GitLabPackageTag> tags;
    private GitLabPackagePipeline pipeline;
    private List<GitLabPackagePipeline> pipelines;
    private List<GitLabPackageVersion> versions;

    private GitLabPackageBuilder() {}

    public static GitLabPackageBuilder builder() {
        return new GitLabPackageBuilder();
    }

    public static GitLabPackageBuilder builder(final GitLabPackage from) {
        return new GitLabPackageBuilder()
                .id(from.id())
                .name(from.name())
                .conanPackageName(from.conanPackageName())
                .version(from.version())
                .packageType(from.packageType())
                .status(from.status())
                .links(from.links())
                .createdAt(from.createdAt())
                .lastDownloadedAt(from.lastDownloadedAt())
                .creatorId(from.creatorId())
                .projectId(from.projectId())
                .projectPath(from.projectPath())
                .tags(from.tags())
                .pipeline(from.pipeline())
                .pipelines(from.pipelines())
                .versions(from.versions());
    }

    public GitLabPackageBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPackageBuilder conanPackageName(final String conanPackageName) {
        this.conanPackageName = conanPackageName;
        return this;
    }

    public GitLabPackageBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabPackageBuilder packageType(final GitLabPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabPackageBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabPackageBuilder links(final GitLabPackageLinks links) {
        this.links = links;
        return this;
    }

    public GitLabPackageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackageBuilder lastDownloadedAt(final Instant lastDownloadedAt) {
        this.lastDownloadedAt = lastDownloadedAt;
        return this;
    }

    public GitLabPackageBuilder creatorId(final Long creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabPackageBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPackageBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPackageBuilder tags(final List<GitLabPackageTag> tags) {
        this.tags = tags;
        return this;
    }

    public GitLabPackageBuilder pipeline(final GitLabPackagePipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabPackageBuilder pipelines(final List<GitLabPackagePipeline> pipelines) {
        this.pipelines = pipelines;
        return this;
    }

    public GitLabPackageBuilder versions(final List<GitLabPackageVersion> versions) {
        this.versions = versions;
        return this;
    }

    public GitLabPackage build() {
        return new GitLabPackage(id, name, conanPackageName, version, packageType, status, links, createdAt, lastDownloadedAt, creatorId, projectId, projectPath, tags, pipeline, pipelines, versions);
    }
}
