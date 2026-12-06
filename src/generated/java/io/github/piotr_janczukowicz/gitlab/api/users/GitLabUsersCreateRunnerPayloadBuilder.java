package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabUsersCreateRunnerPayloadBuilder {

    private GitLabRunnerType runnerType;
    private Long groupId;
    private Long projectId;
    private String description;
    private String maintenanceNote;
    private Boolean paused;
    private Boolean locked;
    private GitLabUsersCreateRunnerAccessLevel accessLevel;
    private Boolean runUntagged;
    private List<String> tagList;
    private Integer maximumTimeout;
    private Instant tokenExpiresAt;
    private Instant tokenRotationDeadline;

    private GitLabUsersCreateRunnerPayloadBuilder() {}

    public static GitLabUsersCreateRunnerPayloadBuilder builder() {
        return new GitLabUsersCreateRunnerPayloadBuilder();
    }

    public static GitLabUsersCreateRunnerPayloadBuilder builder(final GitLabUsersCreateRunnerPayload from) {
        return new GitLabUsersCreateRunnerPayloadBuilder()
                .runnerType(from.runnerType())
                .groupId(from.groupId())
                .projectId(from.projectId())
                .description(from.description())
                .maintenanceNote(from.maintenanceNote())
                .paused(from.paused())
                .locked(from.locked())
                .accessLevel(from.accessLevel())
                .runUntagged(from.runUntagged())
                .tagList(from.tagList())
                .maximumTimeout(from.maximumTimeout())
                .tokenExpiresAt(from.tokenExpiresAt())
                .tokenRotationDeadline(from.tokenRotationDeadline());
    }

    public GitLabUsersCreateRunnerPayloadBuilder runnerType(final GitLabRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder accessLevel(final GitLabUsersCreateRunnerAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitLabUsersCreateRunnerPayloadBuilder tokenRotationDeadline(final Instant tokenRotationDeadline) {
        this.tokenRotationDeadline = tokenRotationDeadline;
        return this;
    }

    public GitLabUsersCreateRunnerPayload build() {
        return new GitLabUsersCreateRunnerPayload(runnerType, groupId, projectId, description, maintenanceNote, paused, locked, accessLevel, runUntagged, tagList, maximumTimeout, tokenExpiresAt, tokenRotationDeadline);
    }
}
