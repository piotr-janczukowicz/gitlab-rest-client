package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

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
public final class GitLabRelatedIssueBuilder {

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
    private GitLabRelatedIssueType type;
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
    private GitLabRelatedIssueLinks links;
    private GitLabIssuableReferences references;
    private GitLabRelatedIssueSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private Boolean imported;
    private String importedFrom;
    private String serviceDeskReplyTo;
    private Long epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;
    private Long issueLinkId;
    private GitLabIssueLinkType linkType;
    private Instant linkCreatedAt;
    private Instant linkUpdatedAt;

    private GitLabRelatedIssueBuilder() {}

    public static GitLabRelatedIssueBuilder builder() {
        return new GitLabRelatedIssueBuilder();
    }

    public static GitLabRelatedIssueBuilder builder(final GitLabRelatedIssue from) {
        return new GitLabRelatedIssueBuilder()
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
                .issueLinkId(from.issueLinkId())
                .linkType(from.linkType())
                .linkCreatedAt(from.linkCreatedAt())
                .linkUpdatedAt(from.linkUpdatedAt());
    }

    public GitLabRelatedIssueBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabRelatedIssueBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabRelatedIssueBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabRelatedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabRelatedIssueBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRelatedIssueBuilder state(final GitLabIssueState state) {
        this.state = state;
        return this;
    }

    public GitLabRelatedIssueBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabRelatedIssueBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabRelatedIssueBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabRelatedIssueBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabRelatedIssueBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabRelatedIssueBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabRelatedIssueBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabRelatedIssueBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabRelatedIssueBuilder type(final GitLabRelatedIssueType type) {
        this.type = type;
        return this;
    }

    public GitLabRelatedIssueBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabRelatedIssueBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabRelatedIssueBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabRelatedIssueBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabRelatedIssueBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabRelatedIssueBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabRelatedIssueBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabRelatedIssueBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabRelatedIssueBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabRelatedIssueBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabRelatedIssueBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabRelatedIssueBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabRelatedIssueBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabRelatedIssueBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabRelatedIssueBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabRelatedIssueBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabRelatedIssueBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabRelatedIssueBuilder links(final GitLabRelatedIssueLinks links) {
        this.links = links;
        return this;
    }

    public GitLabRelatedIssueBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabRelatedIssueBuilder severity(final GitLabRelatedIssueSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabRelatedIssueBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabRelatedIssueBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabRelatedIssueBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabRelatedIssueBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabRelatedIssueBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabRelatedIssueBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabRelatedIssueBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabRelatedIssueBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabRelatedIssueBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabRelatedIssueBuilder issueLinkId(final Long issueLinkId) {
        this.issueLinkId = issueLinkId;
        return this;
    }

    public GitLabRelatedIssueBuilder linkType(final GitLabIssueLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabRelatedIssueBuilder linkCreatedAt(final Instant linkCreatedAt) {
        this.linkCreatedAt = linkCreatedAt;
        return this;
    }

    public GitLabRelatedIssueBuilder linkUpdatedAt(final Instant linkUpdatedAt) {
        this.linkUpdatedAt = linkUpdatedAt;
        return this;
    }

    public GitLabRelatedIssue build() {
        return new GitLabRelatedIssue(id, iid, projectId, title, description, state, createdAt, updatedAt, closedAt, closedBy, labels, milestone, assignees, author, type, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, confidential, discussionLocked, issueType, webUrl, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, imported, importedFrom, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus, issueLinkId, linkType, linkCreatedAt, linkUpdatedAt);
    }
}
