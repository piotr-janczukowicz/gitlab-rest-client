package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerWithUuidBuilder {

    private Long id;
    private String description;
    private String ipAddress;
    private Boolean active;
    private Boolean paused;
    private Boolean isShared;
    private GitLabRunnerType runnerType;
    private String name;
    private Boolean online;
    private GitLabUserBasic createdBy;
    private Instant createdAt;
    private String status;
    private GitLabCiRunnerWithUuidJobExecutionStatus jobExecutionStatus;
    private String uuid;

    private GitLabCiRunnerWithUuidBuilder() {}

    public static GitLabCiRunnerWithUuidBuilder builder() {
        return new GitLabCiRunnerWithUuidBuilder();
    }

    public static GitLabCiRunnerWithUuidBuilder builder(final GitLabCiRunnerWithUuid from) {
        return new GitLabCiRunnerWithUuidBuilder()
                .id(from.id())
                .description(from.description())
                .ipAddress(from.ipAddress())
                .active(from.active())
                .paused(from.paused())
                .isShared(from.isShared())
                .runnerType(from.runnerType())
                .name(from.name())
                .online(from.online())
                .createdBy(from.createdBy())
                .createdAt(from.createdAt())
                .status(from.status())
                .jobExecutionStatus(from.jobExecutionStatus())
                .uuid(from.uuid());
    }

    public GitLabCiRunnerWithUuidBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder ipAddress(final String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder isShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder runnerType(final GitLabRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder online(final Boolean online) {
        this.online = online;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder jobExecutionStatus(final GitLabCiRunnerWithUuidJobExecutionStatus jobExecutionStatus) {
        this.jobExecutionStatus = jobExecutionStatus;
        return this;
    }

    public GitLabCiRunnerWithUuidBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabCiRunnerWithUuid build() {
        return new GitLabCiRunnerWithUuid(id, description, ipAddress, active, paused, isShared, runnerType, name, online, createdBy, createdAt, status, jobExecutionStatus, uuid);
    }
}
