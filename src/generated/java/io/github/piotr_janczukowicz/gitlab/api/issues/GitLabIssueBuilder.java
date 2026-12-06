package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicBaseEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIteration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabIssueBuilder {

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
    private GitLabIssueType type;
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
    private GitLabIssueLinks links;
    private GitLabIssuableReferences references;
    private GitLabIssueSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private Boolean imported;
    private String importedFrom;
    private String serviceDeskReplyTo;
    private Long epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;

    private GitLabIssueBuilder() {}

    public static GitLabIssueBuilder builder() {
        return new GitLabIssueBuilder();
    }

    public static GitLabIssueBuilder builder(final GitLabIssue from) {
        return new GitLabIssueBuilder()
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

    public GitLabIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIssueBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIssueBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIssueBuilder state(final GitLabIssueState state) {
        this.state = state;
        return this;
    }

    public GitLabIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabIssueBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabIssueBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabIssueBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabIssueBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabIssueBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabIssueBuilder type(final GitLabIssueType type) {
        this.type = type;
        return this;
    }

    public GitLabIssueBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabIssueBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabIssueBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabIssueBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabIssueBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabIssueBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIssueBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabIssueBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabIssueBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabIssueBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabIssueBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabIssueBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabIssueBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabIssueBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabIssueBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabIssueBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabIssueBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabIssueBuilder links(final GitLabIssueLinks links) {
        this.links = links;
        return this;
    }

    public GitLabIssueBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabIssueBuilder severity(final GitLabIssueSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabIssueBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabIssueBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabIssueBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabIssueBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabIssueBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabIssueBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabIssueBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabIssueBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabIssueBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabIssue build() {
        return new GitLabIssue(id, iid, projectId, title, description, state, createdAt, updatedAt, closedAt, closedBy, labels, milestone, assignees, author, type, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, confidential, discussionLocked, issueType, webUrl, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, imported, importedFrom, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus);
    }
}
