package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectIssuesCreatePayloadBuilder {

    private String title;
    private Instant createdAt;
    private Integer mergeRequestToResolveDiscussionsOf;
    private String discussionToResolve;
    private Long iid;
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
    private GitLabProjectIssuesCreateIssueType issueType;
    private GitLabProjectIssuesCreateSeverity severity;
    private Integer weight;
    private Long epicId;
    private Long epicIid;

    private GitLabProjectIssuesCreatePayloadBuilder() {}

    public static GitLabProjectIssuesCreatePayloadBuilder builder() {
        return new GitLabProjectIssuesCreatePayloadBuilder();
    }

    public static GitLabProjectIssuesCreatePayloadBuilder builder(final GitLabProjectIssuesCreatePayload from) {
        return new GitLabProjectIssuesCreatePayloadBuilder()
                .title(from.title())
                .createdAt(from.createdAt())
                .mergeRequestToResolveDiscussionsOf(from.mergeRequestToResolveDiscussionsOf())
                .discussionToResolve(from.discussionToResolve())
                .iid(from.iid())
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
                .epicIid(from.epicIid());
    }

    public GitLabProjectIssuesCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder mergeRequestToResolveDiscussionsOf(final Integer mergeRequestToResolveDiscussionsOf) {
        this.mergeRequestToResolveDiscussionsOf = mergeRequestToResolveDiscussionsOf;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder discussionToResolve(final String discussionToResolve) {
        this.discussionToResolve = discussionToResolve;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder issueType(final GitLabProjectIssuesCreateIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder severity(final GitLabProjectIssuesCreateSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder epicId(final Long epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssuesCreatePayloadBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabProjectIssuesCreatePayload build() {
        return new GitLabProjectIssuesCreatePayload(title, createdAt, mergeRequestToResolveDiscussionsOf, discussionToResolve, iid, description, assigneeIds, assigneeId, milestoneId, milestone, labels, addLabels, removeLabels, dueDate, startDate, confidential, discussionLocked, issueType, severity, weight, epicId, epicIid);
    }
}
