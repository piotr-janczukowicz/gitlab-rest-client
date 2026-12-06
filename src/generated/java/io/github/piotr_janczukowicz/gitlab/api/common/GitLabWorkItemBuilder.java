package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabWorkItemBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private GitLabUserBasic closedBy;
    private List<String> labels;
    private GitLabMilestone milestone;
    private List<GitLabUserBasic> assignees;
    private GitLabUserBasic author;
    private String type;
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
    private GitLabInstanceSearchListItemLinks links;
    private GitLabIssuableReferences references;
    private GitLabInstanceSearchListItemSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private Boolean imported;
    private String importedFrom;
    private String serviceDeskReplyTo;
    private String epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;

    private GitLabWorkItemBuilder() {}

    public static GitLabWorkItemBuilder builder() {
        return new GitLabWorkItemBuilder();
    }

    public static GitLabWorkItemBuilder builder(final GitLabWorkItem from) {
        return new GitLabWorkItemBuilder()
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
                .healthStatus(from.healthStatus());
    }

    public GitLabWorkItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWorkItemBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabWorkItemBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWorkItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabWorkItemBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabWorkItemBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabWorkItemBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWorkItemBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabWorkItemBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabWorkItemBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabWorkItemBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabWorkItemBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabWorkItemBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabWorkItemBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabWorkItemBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabWorkItemBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabWorkItemBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabWorkItemBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabWorkItemBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabWorkItemBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabWorkItemBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWorkItemBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabWorkItemBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabWorkItemBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabWorkItemBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabWorkItemBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabWorkItemBuilder links(final GitLabInstanceSearchListItemLinks links) {
        this.links = links;
        return this;
    }

    public GitLabWorkItemBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabWorkItemBuilder severity(final GitLabInstanceSearchListItemSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabWorkItemBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabWorkItemBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabWorkItemBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabWorkItemBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabWorkItemBuilder epicIid(final String epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabWorkItemBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabWorkItemBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabWorkItemBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWorkItem build() {
        return new GitLabWorkItem(id, iid, projectId, title, description, state, createdAt, updatedAt, closedAt, closedBy, labels, milestone, assignees, author, type, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, confidential, discussionLocked, issueType, webUrl, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, imported, importedFrom, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus);
    }
}
