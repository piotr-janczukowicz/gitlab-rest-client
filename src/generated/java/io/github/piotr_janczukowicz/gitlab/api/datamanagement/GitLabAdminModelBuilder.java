package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAdminModelBuilder {

    private GitLabAdminModelRecordIdentifier recordIdentifier;
    private String modelClass;
    private Instant createdAt;
    private Long fileSize;
    private GitLabAdminModelChecksumInformation checksumInformation;

    private GitLabAdminModelBuilder() {}

    public static GitLabAdminModelBuilder builder() {
        return new GitLabAdminModelBuilder();
    }

    public static GitLabAdminModelBuilder builder(final GitLabAdminModel from) {
        return new GitLabAdminModelBuilder()
                .recordIdentifier(from.recordIdentifier())
                .modelClass(from.modelClass())
                .createdAt(from.createdAt())
                .fileSize(from.fileSize())
                .checksumInformation(from.checksumInformation());
    }

    public GitLabAdminModelBuilder recordIdentifier(final GitLabAdminModelRecordIdentifier recordIdentifier) {
        this.recordIdentifier = recordIdentifier;
        return this;
    }

    public GitLabAdminModelBuilder modelClass(final String modelClass) {
        this.modelClass = modelClass;
        return this;
    }

    public GitLabAdminModelBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAdminModelBuilder fileSize(final Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }

    public GitLabAdminModelBuilder checksumInformation(final GitLabAdminModelChecksumInformation checksumInformation) {
        this.checksumInformation = checksumInformation;
        return this;
    }

    public GitLabAdminModel build() {
        return new GitLabAdminModel(recordIdentifier, modelClass, createdAt, fileSize, checksumInformation);
    }
}
