package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabImportOfflineExportBuilder {

    private Long id;
    private GitLabImportOfflineExportStatus status;
    private String sourceHostname;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean hasFailures;
    private String bucket;
    private String exportPrefix;

    private GitLabImportOfflineExportBuilder() {}

    public static GitLabImportOfflineExportBuilder builder() {
        return new GitLabImportOfflineExportBuilder();
    }

    public static GitLabImportOfflineExportBuilder builder(final GitLabImportOfflineExport from) {
        return new GitLabImportOfflineExportBuilder()
                .id(from.id())
                .status(from.status())
                .sourceHostname(from.sourceHostname())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .hasFailures(from.hasFailures())
                .bucket(from.bucket())
                .exportPrefix(from.exportPrefix());
    }

    public GitLabImportOfflineExportBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabImportOfflineExportBuilder status(final GitLabImportOfflineExportStatus status) {
        this.status = status;
        return this;
    }

    public GitLabImportOfflineExportBuilder sourceHostname(final String sourceHostname) {
        this.sourceHostname = sourceHostname;
        return this;
    }

    public GitLabImportOfflineExportBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabImportOfflineExportBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabImportOfflineExportBuilder hasFailures(final Boolean hasFailures) {
        this.hasFailures = hasFailures;
        return this;
    }

    public GitLabImportOfflineExportBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitLabImportOfflineExportBuilder exportPrefix(final String exportPrefix) {
        this.exportPrefix = exportPrefix;
        return this;
    }

    public GitLabImportOfflineExport build() {
        return new GitLabImportOfflineExport(id, status, sourceHostname, createdAt, updatedAt, hasFailures, bucket, exportPrefix);
    }
}
