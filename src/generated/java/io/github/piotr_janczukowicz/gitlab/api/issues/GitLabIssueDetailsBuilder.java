package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicBaseEntity;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIteration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabIssueDetailsBuilder {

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
    private GitLabIssueDetailsType type;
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
    private GitLabIssueDetailsLinks links;
    private GitLabIssuableReferences references;
    private GitLabIssueDetailsSeverity severity;
    private Boolean subscribed;
    private Long movedToId;
    private Boolean imported;
    private String importedFrom;
    private String serviceDeskReplyTo;
    private Long epicIid;
    private GitLabEpicBaseEntity epic;
    private GitLabIteration iteration;
    private String healthStatus;
    private Integer lockVersion;

    private GitLabIssueDetailsBuilder() {}

    public static GitLabIssueDetailsBuilder builder() {
        return new GitLabIssueDetailsBuilder();
    }

    public static GitLabIssueDetailsBuilder builder(final GitLabIssueDetails from) {
        return new GitLabIssueDetailsBuilder()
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
                .lockVersion(from.lockVersion());
    }

    public GitLabIssueDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIssueDetailsBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueDetailsBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabIssueDetailsBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIssueDetailsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIssueDetailsBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabIssueDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIssueDetailsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIssueDetailsBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabIssueDetailsBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabIssueDetailsBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabIssueDetailsBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabIssueDetailsBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabIssueDetailsBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabIssueDetailsBuilder type(final GitLabIssueDetailsType type) {
        this.type = type;
        return this;
    }

    public GitLabIssueDetailsBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabIssueDetailsBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabIssueDetailsBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabIssueDetailsBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabIssueDetailsBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabIssueDetailsBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIssueDetailsBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabIssueDetailsBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabIssueDetailsBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabIssueDetailsBuilder issueType(final String issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabIssueDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabIssueDetailsBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabIssueDetailsBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabIssueDetailsBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabIssueDetailsBuilder blockingIssuesCount(final Integer blockingIssuesCount) {
        this.blockingIssuesCount = blockingIssuesCount;
        return this;
    }

    public GitLabIssueDetailsBuilder hasTasks(final Boolean hasTasks) {
        this.hasTasks = hasTasks;
        return this;
    }

    public GitLabIssueDetailsBuilder taskStatus(final String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public GitLabIssueDetailsBuilder links(final GitLabIssueDetailsLinks links) {
        this.links = links;
        return this;
    }

    public GitLabIssueDetailsBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabIssueDetailsBuilder severity(final GitLabIssueDetailsSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabIssueDetailsBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabIssueDetailsBuilder movedToId(final Long movedToId) {
        this.movedToId = movedToId;
        return this;
    }

    public GitLabIssueDetailsBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabIssueDetailsBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabIssueDetailsBuilder serviceDeskReplyTo(final String serviceDeskReplyTo) {
        this.serviceDeskReplyTo = serviceDeskReplyTo;
        return this;
    }

    public GitLabIssueDetailsBuilder epicIid(final Long epicIid) {
        this.epicIid = epicIid;
        return this;
    }

    public GitLabIssueDetailsBuilder epic(final GitLabEpicBaseEntity epic) {
        this.epic = epic;
        return this;
    }

    public GitLabIssueDetailsBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabIssueDetailsBuilder healthStatus(final String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabIssueDetailsBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabIssueDetails build() {
        return new GitLabIssueDetails(id, iid, projectId, title, description, state, createdAt, updatedAt, closedAt, closedBy, labels, milestone, assignees, author, type, assignee, userNotesCount, mergeRequestsCount, upvotes, downvotes, startDate, dueDate, confidential, discussionLocked, issueType, webUrl, timeStats, taskCompletionStatus, weight, blockingIssuesCount, hasTasks, taskStatus, links, references, severity, subscribed, movedToId, imported, importedFrom, serviceDeskReplyTo, epicIid, epic, iteration, healthStatus, lockVersion);
    }
}
