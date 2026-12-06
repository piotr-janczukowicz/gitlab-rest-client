package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectExportStatusBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private GitLabProjectExportStatusExportStatus exportStatus;
    private GitLabProjectExportStatusLinks links;

    private GitLabProjectExportStatusBuilder() {}

    public static GitLabProjectExportStatusBuilder builder() {
        return new GitLabProjectExportStatusBuilder();
    }

    public static GitLabProjectExportStatusBuilder builder(final GitLabProjectExportStatus from) {
        return new GitLabProjectExportStatusBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .exportStatus(from.exportStatus())
                .links(from.links());
    }

    public GitLabProjectExportStatusBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectExportStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectExportStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectExportStatusBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectExportStatusBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectExportStatusBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectExportStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectExportStatusBuilder exportStatus(final GitLabProjectExportStatusExportStatus exportStatus) {
        this.exportStatus = exportStatus;
        return this;
    }

    public GitLabProjectExportStatusBuilder links(final GitLabProjectExportStatusLinks links) {
        this.links = links;
        return this;
    }

    public GitLabProjectExportStatus build() {
        return new GitLabProjectExportStatus(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, exportStatus, links);
    }
}
