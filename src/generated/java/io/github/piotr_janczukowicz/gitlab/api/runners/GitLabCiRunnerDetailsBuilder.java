package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicGroupDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabCiRunnerDetailsBuilder {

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
    private GitLabCiRunnerDetailsJobExecutionStatus jobExecutionStatus;
    private String uuid;
    private List<String> tagList;
    private Boolean runUntagged;
    private Boolean locked;
    private Integer maximumTimeout;
    private String accessLevel;
    private Instant tokenExpiresAt;
    private String version;
    private String revision;
    private String platform;
    private String architecture;
    private Instant contactedAt;
    private String maintenanceNote;
    private List<GitLabBasicProjectDetails> projects;
    private List<GitLabBasicGroupDetails> groups;

    private GitLabCiRunnerDetailsBuilder() {}

    public static GitLabCiRunnerDetailsBuilder builder() {
        return new GitLabCiRunnerDetailsBuilder();
    }

    public static GitLabCiRunnerDetailsBuilder builder(final GitLabCiRunnerDetails from) {
        return new GitLabCiRunnerDetailsBuilder()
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
                .uuid(from.uuid())
                .tagList(from.tagList())
                .runUntagged(from.runUntagged())
                .locked(from.locked())
                .maximumTimeout(from.maximumTimeout())
                .accessLevel(from.accessLevel())
                .tokenExpiresAt(from.tokenExpiresAt())
                .version(from.version())
                .revision(from.revision())
                .platform(from.platform())
                .architecture(from.architecture())
                .contactedAt(from.contactedAt())
                .maintenanceNote(from.maintenanceNote())
                .projects(from.projects())
                .groups(from.groups());
    }

    public GitLabCiRunnerDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder ipAddress(final String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder isShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder runnerType(final GitLabRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder online(final Boolean online) {
        this.online = online;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder createdBy(final GitLabUserBasic createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder jobExecutionStatus(final GitLabCiRunnerDetailsJobExecutionStatus jobExecutionStatus) {
        this.jobExecutionStatus = jobExecutionStatus;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder accessLevel(final String accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder contactedAt(final Instant contactedAt) {
        this.contactedAt = contactedAt;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder projects(final List<GitLabBasicProjectDetails> projects) {
        this.projects = projects;
        return this;
    }

    public GitLabCiRunnerDetailsBuilder groups(final List<GitLabBasicGroupDetails> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabCiRunnerDetails build() {
        return new GitLabCiRunnerDetails(id, description, ipAddress, active, paused, isShared, runnerType, name, online, createdBy, createdAt, status, jobExecutionStatus, uuid, tagList, runUntagged, locked, maximumTimeout, accessLevel, tokenExpiresAt, version, revision, platform, architecture, contactedAt, maintenanceNote, projects, groups);
    }
}
