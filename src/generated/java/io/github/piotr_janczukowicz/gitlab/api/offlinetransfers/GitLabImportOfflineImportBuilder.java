package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabImportOfflineImportBuilder {

    private Long id;
    private GitLabImportOfflineImportStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean hasFailures;
    private String bucket;
    private String exportPrefix;

    private GitLabImportOfflineImportBuilder() {}

    public static GitLabImportOfflineImportBuilder builder() {
        return new GitLabImportOfflineImportBuilder();
    }

    public static GitLabImportOfflineImportBuilder builder(final GitLabImportOfflineImport from) {
        return new GitLabImportOfflineImportBuilder()
                .id(from.id())
                .status(from.status())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .hasFailures(from.hasFailures())
                .bucket(from.bucket())
                .exportPrefix(from.exportPrefix());
    }

    public GitLabImportOfflineImportBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabImportOfflineImportBuilder status(final GitLabImportOfflineImportStatus status) {
        this.status = status;
        return this;
    }

    public GitLabImportOfflineImportBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabImportOfflineImportBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabImportOfflineImportBuilder hasFailures(final Boolean hasFailures) {
        this.hasFailures = hasFailures;
        return this;
    }

    public GitLabImportOfflineImportBuilder bucket(final String bucket) {
        this.bucket = bucket;
        return this;
    }

    public GitLabImportOfflineImportBuilder exportPrefix(final String exportPrefix) {
        this.exportPrefix = exportPrefix;
        return this;
    }

    public GitLabImportOfflineImport build() {
        return new GitLabImportOfflineImport(id, status, createdAt, updatedAt, hasFailures, bucket, exportPrefix);
    }
}
