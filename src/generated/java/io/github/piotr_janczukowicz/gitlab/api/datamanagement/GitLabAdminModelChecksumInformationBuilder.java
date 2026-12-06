package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAdminModelChecksumInformationBuilder {

    private String checksum;
    private Instant lastChecksum;
    private String checksumState;
    private Integer checksumRetryCount;
    private Instant checksumRetryAt;
    private String checksumFailure;

    private GitLabAdminModelChecksumInformationBuilder() {}

    public static GitLabAdminModelChecksumInformationBuilder builder() {
        return new GitLabAdminModelChecksumInformationBuilder();
    }

    public static GitLabAdminModelChecksumInformationBuilder builder(final GitLabAdminModelChecksumInformation from) {
        return new GitLabAdminModelChecksumInformationBuilder()
                .checksum(from.checksum())
                .lastChecksum(from.lastChecksum())
                .checksumState(from.checksumState())
                .checksumRetryCount(from.checksumRetryCount())
                .checksumRetryAt(from.checksumRetryAt())
                .checksumFailure(from.checksumFailure());
    }

    public GitLabAdminModelChecksumInformationBuilder checksum(final String checksum) {
        this.checksum = checksum;
        return this;
    }

    public GitLabAdminModelChecksumInformationBuilder lastChecksum(final Instant lastChecksum) {
        this.lastChecksum = lastChecksum;
        return this;
    }

    public GitLabAdminModelChecksumInformationBuilder checksumState(final String checksumState) {
        this.checksumState = checksumState;
        return this;
    }

    public GitLabAdminModelChecksumInformationBuilder checksumRetryCount(final Integer checksumRetryCount) {
        this.checksumRetryCount = checksumRetryCount;
        return this;
    }

    public GitLabAdminModelChecksumInformationBuilder checksumRetryAt(final Instant checksumRetryAt) {
        this.checksumRetryAt = checksumRetryAt;
        return this;
    }

    public GitLabAdminModelChecksumInformationBuilder checksumFailure(final String checksumFailure) {
        this.checksumFailure = checksumFailure;
        return this;
    }

    public GitLabAdminModelChecksumInformation build() {
        return new GitLabAdminModelChecksumInformation(checksum, lastChecksum, checksumState, checksumRetryCount, checksumRetryAt, checksumFailure);
    }
}
