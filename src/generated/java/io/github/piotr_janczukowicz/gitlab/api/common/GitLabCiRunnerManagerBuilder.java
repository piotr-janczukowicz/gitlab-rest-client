package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerManagerBuilder {

    private Long id;
    private String systemId;
    private String version;
    private String revision;
    private String platform;
    private String architecture;
    private Instant createdAt;
    private Instant contactedAt;
    private String ipAddress;
    private String status;
    private GitLabCiRunnerManagerJobExecutionStatus jobExecutionStatus;

    private GitLabCiRunnerManagerBuilder() {}

    public static GitLabCiRunnerManagerBuilder builder() {
        return new GitLabCiRunnerManagerBuilder();
    }

    public static GitLabCiRunnerManagerBuilder builder(final GitLabCiRunnerManager from) {
        return new GitLabCiRunnerManagerBuilder()
                .id(from.id())
                .systemId(from.systemId())
                .version(from.version())
                .revision(from.revision())
                .platform(from.platform())
                .architecture(from.architecture())
                .createdAt(from.createdAt())
                .contactedAt(from.contactedAt())
                .ipAddress(from.ipAddress())
                .status(from.status())
                .jobExecutionStatus(from.jobExecutionStatus());
    }

    public GitLabCiRunnerManagerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerManagerBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabCiRunnerManagerBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabCiRunnerManagerBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabCiRunnerManagerBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabCiRunnerManagerBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabCiRunnerManagerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerManagerBuilder contactedAt(final Instant contactedAt) {
        this.contactedAt = contactedAt;
        return this;
    }

    public GitLabCiRunnerManagerBuilder ipAddress(final String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public GitLabCiRunnerManagerBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiRunnerManagerBuilder jobExecutionStatus(final GitLabCiRunnerManagerJobExecutionStatus jobExecutionStatus) {
        this.jobExecutionStatus = jobExecutionStatus;
        return this;
    }

    public GitLabCiRunnerManager build() {
        return new GitLabCiRunnerManager(id, systemId, version, revision, platform, architecture, createdAt, contactedAt, ipAddress, status, jobExecutionStatus);
    }
}
