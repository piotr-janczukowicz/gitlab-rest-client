package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectImportEntityBuilder {

    private Long id;
    private String name;
    private String fullPath;
    private String fullName;
    private String refsUrl;
    private Boolean forked;
    private String importSource;
    private GitLabProjectImportEntityImportStatus importStatus;
    private String humanImportStatusName;
    private String providerLink;
    private String importError;
    private String importWarning;
    private String relationType;

    private GitLabProjectImportEntityBuilder() {}

    public static GitLabProjectImportEntityBuilder builder() {
        return new GitLabProjectImportEntityBuilder();
    }

    public static GitLabProjectImportEntityBuilder builder(final GitLabProjectImportEntity from) {
        return new GitLabProjectImportEntityBuilder()
                .id(from.id())
                .name(from.name())
                .fullPath(from.fullPath())
                .fullName(from.fullName())
                .refsUrl(from.refsUrl())
                .forked(from.forked())
                .importSource(from.importSource())
                .importStatus(from.importStatus())
                .humanImportStatusName(from.humanImportStatusName())
                .providerLink(from.providerLink())
                .importError(from.importError())
                .importWarning(from.importWarning())
                .relationType(from.relationType());
    }

    public GitLabProjectImportEntityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectImportEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectImportEntityBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabProjectImportEntityBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabProjectImportEntityBuilder refsUrl(final String refsUrl) {
        this.refsUrl = refsUrl;
        return this;
    }

    public GitLabProjectImportEntityBuilder forked(final Boolean forked) {
        this.forked = forked;
        return this;
    }

    public GitLabProjectImportEntityBuilder importSource(final String importSource) {
        this.importSource = importSource;
        return this;
    }

    public GitLabProjectImportEntityBuilder importStatus(final GitLabProjectImportEntityImportStatus importStatus) {
        this.importStatus = importStatus;
        return this;
    }

    public GitLabProjectImportEntityBuilder humanImportStatusName(final String humanImportStatusName) {
        this.humanImportStatusName = humanImportStatusName;
        return this;
    }

    public GitLabProjectImportEntityBuilder providerLink(final String providerLink) {
        this.providerLink = providerLink;
        return this;
    }

    public GitLabProjectImportEntityBuilder importError(final String importError) {
        this.importError = importError;
        return this;
    }

    public GitLabProjectImportEntityBuilder importWarning(final String importWarning) {
        this.importWarning = importWarning;
        return this;
    }

    public GitLabProjectImportEntityBuilder relationType(final String relationType) {
        this.relationType = relationType;
        return this;
    }

    public GitLabProjectImportEntity build() {
        return new GitLabProjectImportEntity(id, name, fullPath, fullName, refsUrl, forked, importSource, importStatus, humanImportStatusName, providerLink, importError, importWarning, relationType);
    }
}
