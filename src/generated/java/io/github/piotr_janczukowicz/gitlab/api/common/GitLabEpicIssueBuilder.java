package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabEpicIssueBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private GitLabIssueState state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private GitLabUserBasic closedBy;
    private List<String> labels;
    private GitLabMilestone milestone;
    private List<GitLabUserBasic> assignees;
    private GitLabUserBasic author;
    private GitLabEpicIssueType type;
    private GitLabUserBasic assignee;
    private Integer userNotesCount;
    private Integer mergeRequestsCount;
    private Integer upvotes;
    private Integer downvotes;
    private LocalDate startDate;
    private LocalDate dueDate;
    private Boolean confidential;
    private Boolean discussionLocked;
    private String issueType;
    private String webUrl;
    private GitLabIssuableTimeStats timeStats;
    private GitLabTaskCompletionStatus taskCompletionStatus;
    private Integer weight;
    private Integer blockingIssuesCount;
    private Boolean hasTasks;
    private String taskStatus;
    private GitLabEpicIssueLinks links;
    private GitLabIssuableReferences references;
    private GitLabEpicIssueSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private Boolean imported;
    private String importedFrom;
    private String serviceDeskReplyTo;
    private Long epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;
    private Long epicIssueId;
    private Integer relativePosition;

    private GitLabEpicIssueBuilder() {}

    public static GitLabEpicIssueBuilder builder() {
        return new GitLabEpicIssueBuilder();
    }

    public static GitLabEpicIssueBuilder builder(final GitLabEpicIssue from) {
        return new GitLabEpicIssueBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .closedBy(from.closedBy())
                .labels(from.labels())
                .milestone(from.milestone())
                .assignees(from.assignees())
                .author(from.author())
                .type(from.type())
                .assignee(from.assignee())
                .userNotesCount(from.userNotesCount())
                .mergeRequestsCount(from.mergeRequestsCount())
                .upvotes(from.upvotes())
                .downvotes(from.downvotes())
                .startDate(from.startDate())
                .dueDate(from.dueDate())
                .confidential(from.confidential())
                .discussionLocked(from.discussionLocked())
                .issueType(from.issueType())
                .webUrl(from.webUrl())
                .timeStats(from.timeStats())
                .taskCompletionStatus(from.taskCompletionStatus())
                .weight(from.weight())
                .blockingIssuesCount(from.blockingIssuesCount())
                .hasTasks(from.hasTasks())
                .taskStatus(from.taskStatus())
                .links(from.links())
                .references(from.references())
                .severity(from.severity())
                .subscribed(from.subscribed())
                .movedToId(from.movedToId())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .serviceDeskReplyTo(from.serviceDeskReplyTo())
                .epicIid(from.epicIid())
                .epic(from.epic())
                .iteration(from.iteration())
                .healthStatus(from.healthStatus())
                .epicIssueId(from.epicIssueId())
                .relativePosition(from.relativePosition());
    }

    public GitLabEpicIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicIssueBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicIssueBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabEpicIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabEpicIssueBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEpicIssueBuilder state(final GitLabIssueState state) {
        this.state = state;
        return this;
    }

    public GitLabEpicIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabEpicIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabEpicIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabEpicIssueBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabEpicIssueBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabEpicIssueBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabEpicIssueBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabEpicIssueBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabEpicIssueBuilder type(final GitLabEpicIssueType type) {
        this.type = type;
        return this;
    }

    public GitLabEpicIssueBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabEpicIssueBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabEpicIssueBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabEpicIssueBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabEpicIssueBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabEpicIssueBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabEpicIssueBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabEpicIssueBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabEpicIssueBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabEpicIssueBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabEpicIssueBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabEpicIssueBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabEpicIssueBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabEpicIssueBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabEpicIssueBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabEpicIssueBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabEpicIssueBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabEpicIssueBuilder links(final GitLabEpicIssueLinks links) {
        this.links = links;
        return this;
    }

    public GitLabEpicIssueBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabEpicIssueBuilder severity(final GitLabEpicIssueSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabEpicIssueBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabEpicIssueBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabEpicIssueBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabEpicIssueBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabEpicIssueBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabEpicIssueBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabEpicIssueBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabEpicIssueBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabEpicIssueBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabEpicIssueBuilder epicIssueId(final Long epicIssueId) {
        this.epicIssueId = epicIssueId;
        return this;
    }

    public GitLabEpicIssueBuilder relativePosition(final Integer relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabEpicIssue build() {
        return new GitLabEpicIssue(id, iid, projectId, title, description, state, createdAt, updatedAt, closedAt, closedBy, labels, milestone, assignees, author, type, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, confidential, discussionLocked, issueType, webUrl, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, imported, importedFrom, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus, epicIssueId, relativePosition);
    }
}
