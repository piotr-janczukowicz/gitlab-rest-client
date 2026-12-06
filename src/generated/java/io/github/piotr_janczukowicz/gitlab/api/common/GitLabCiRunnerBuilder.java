package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerBuilder {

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
    private GitLabCiRunnerJobExecutionStatus jobExecutionStatus;

    private GitLabCiRunnerBuilder() {}

    public static GitLabCiRunnerBuilder builder() {
        return new GitLabCiRunnerBuilder();
    }

    public static GitLabCiRunnerBuilder builder(final GitLabCiRunner from) {
        return new GitLabCiRunnerBuilder()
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
                .jobExecutionStatus(from.jobExecutionStatus());
    }

    public GitLabCiRunnerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerBuilder ipAddress(final String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public GitLabCiRunnerBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCiRunnerBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabCiRunnerBuilder isShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }

    public GitLabCiRunnerBuilder runnerType(final GitLabRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabCiRunnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiRunnerBuilder online(final Boolean online) {
        this.online = online;
        return this;
    }

    public GitLabCiRunnerBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabCiRunnerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiRunnerBuilder jobExecutionStatus(final GitLabCiRunnerJobExecutionStatus jobExecutionStatus) {
        this.jobExecutionStatus = jobExecutionStatus;
        return this;
    }

    public GitLabCiRunner build() {
        return new GitLabCiRunner(id, description, ipAddress, active, paused, isShared, runnerType, name, online, createdBy, createdAt, status, jobExecutionStatus);
    }
}
