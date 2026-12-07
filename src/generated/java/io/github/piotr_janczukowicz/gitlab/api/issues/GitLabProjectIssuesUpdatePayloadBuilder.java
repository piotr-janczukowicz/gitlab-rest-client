package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectIssuesUpdatePayloadBuilder {

    private String title;
    private Instant updatedAt;
    private GitLabProjectIssuesUpdateStateEvent stateEvent;
    private Integer lockVersion;
    private String description;
    private List<Long> assigneeIds;
    private Long assigneeId;
    private Long milestoneId;
    private String milestone;
    private List<String> labels;
    private List<String> addLabels;
    private List<String> removeLabels;
    private LocalDate dueDate;
    private LocalDate startDate;
    private Boolean confidential;
    private Boolean discussionLocked;
    private GitLabProjectIssuesUpdateIssueType issueType;
    private GitLabProjectIssuesUpdateSeverity severity;
    private Integer weight;
    private Long epicId;
    private Long epicIid;
    private Instant createdAt;

    private GitLabProjectIssuesUpdatePayloadBuilder() {}

    public static GitLabProjectIssuesUpdatePayloadBuilder builder() {
        return new GitLabProjectIssuesUpdatePayloadBuilder();
    }

    public static GitLabProjectIssuesUpdatePayloadBuilder builder(final GitLabProjectIssuesUpdatePayload from) {
        return new GitLabProjectIssuesUpdatePayloadBuilder()
                .title(from.title())
                .updatedAt(from.updatedAt())
                .stateEvent(from.stateEvent())
                .lockVersion(from.lockVersion())
                .description(from.description())
                .assigneeIds(from.assigneeIds())
                .assigneeId(from.assigneeId())
                .milestoneId(from.milestoneId())
                .milestone(from.milestone())
                .labels(from.labels())
                .addLabels(from.addLabels())
                .removeLabels(from.removeLabels())
                .dueDate(from.dueDate())
                .startDate(from.startDate())
                .confidential(from.confidential())
                .discussionLocked(from.discussionLocked())
                .issueType(from.issueType())
                .severity(from.severity())
                .weight(from.weight())
                .epicId(from.epicId())
                .epicIid(from.epicIid())
                .createdAt(from.createdAt());
    }

    public GitLabProjectIssuesUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder stateEvent(final GitLabProjectIssuesUpdateStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder issueType(final GitLabProjectIssuesUpdateIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder severity(final GitLabProjectIssuesUpdateSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder epicId(final Long epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabProjectIssuesUpdatePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectIssuesUpdatePayload build() {
        return new GitLabProjectIssuesUpdatePayload(title, updatedAt, stateEvent, lockVersion, description, assigneeIds, assigneeId, milestoneId, milestone, labels, addLabels, removeLabels, dueDate, startDate, confidential, discussionLocked, issueType, severity, weight, epicId, epicIid, createdAt);
    }
}
