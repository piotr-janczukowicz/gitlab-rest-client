package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDependencyListExportBuilder {

    private Long id;
    private String status;
    private Boolean hasFinished;
    private String exportType;
    private Boolean sendEmail;
    private Instant expiresAt;
    private String self;
    private String download;

    private GitLabDependencyListExportBuilder() {}

    public static GitLabDependencyListExportBuilder builder() {
        return new GitLabDependencyListExportBuilder();
    }

    public static GitLabDependencyListExportBuilder builder(final GitLabDependencyListExport from) {
        return new GitLabDependencyListExportBuilder()
                .id(from.id())
                .status(from.status())
                .hasFinished(from.hasFinished())
                .exportType(from.exportType())
                .sendEmail(from.sendEmail())
                .expiresAt(from.expiresAt())
                .self(from.self())
                .download(from.download());
    }

    public GitLabDependencyListExportBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDependencyListExportBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabDependencyListExportBuilder hasFinished(final Boolean hasFinished) {
        this.hasFinished = hasFinished;
        return this;
    }

    public GitLabDependencyListExportBuilder exportType(final String exportType) {
        this.exportType = exportType;
        return this;
    }

    public GitLabDependencyListExportBuilder sendEmail(final Boolean sendEmail) {
        this.sendEmail = sendEmail;
        return this;
    }

    public GitLabDependencyListExportBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabDependencyListExportBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabDependencyListExportBuilder download(final String download) {
        this.download = download;
        return this;
    }

    public GitLabDependencyListExport build() {
        return new GitLabDependencyListExport(id, status, hasFinished, exportType, sendEmail, expiresAt, self, download);
    }
}
