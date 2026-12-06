package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestBasicBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private GitLabMergeRequestState state;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabUserBasic mergedBy;
    private GitLabUserBasic mergeUser;
    private Instant mergedAt;
    private GitLabUserBasic closedBy;
    private Instant closedAt;
    private String titleHtml;
    private String descriptionHtml;
    private String targetBranch;
    private String sourceBranch;
    private Integer userNotesCount;
    private Integer upvotes;
    private Integer downvotes;
    private GitLabMergeRequestAuthor author;
    private List<GitLabUserBasic> assignees;
    private GitLabUserBasic assignee;
    private List<GitLabUserBasic> reviewers;
    private Long sourceProjectId;
    private Long targetProjectId;
    private List<String> labels;
    private Boolean draft;
    private Boolean imported;
    private String importedFrom;
    private Boolean workInProgress;
    private GitLabMilestone milestone;
    private Boolean mergeWhenPipelineSucceeds;
    private String mergeStatus;
    private String detailedMergeStatus;
    private Instant mergeAfter;
    private String sha;
    private String mergeCommitSha;
    private String squashCommitSha;
    private Boolean discussionLocked;
    private Boolean shouldRemoveSourceBranch;
    private Boolean forceRemoveSourceBranch;
    private Instant preparedAt;
    private Boolean allowCollaboration;
    private Boolean allowMaintainerToPush;
    private String reference;
    private GitLabIssuableReferences references;
    private String webUrl;
    private GitLabIssuableTimeStats timeStats;
    private Boolean squash;
    private Boolean squashOnMerge;
    private GitLabTaskCompletionStatus taskCompletionStatus;
    private Boolean hasConflicts;
    private Boolean blockingDiscussionsResolved;
    private Integer approvalsBeforeMerge;

    private GitLabMergeRequestBasicBuilder() {}

    public static GitLabMergeRequestBasicBuilder builder() {
        return new GitLabMergeRequestBasicBuilder();
    }

    public static GitLabMergeRequestBasicBuilder builder(final GitLabMergeRequestBasic from) {
        return new GitLabMergeRequestBasicBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .mergedBy(from.mergedBy())
                .mergeUser(from.mergeUser())
                .mergedAt(from.mergedAt())
                .closedBy(from.closedBy())
                .closedAt(from.closedAt())
                .titleHtml(from.titleHtml())
                .descriptionHtml(from.descriptionHtml())
                .targetBranch(from.targetBranch())
                .sourceBranch(from.sourceBranch())
                .userNotesCount(from.userNotesCount())
                .upvotes(from.upvotes())
                .downvotes(from.downvotes())
                .author(from.author())
                .assignees(from.assignees())
                .assignee(from.assignee())
                .reviewers(from.reviewers())
                .sourceProjectId(from.sourceProjectId())
                .targetProjectId(from.targetProjectId())
                .labels(from.labels())
                .draft(from.draft())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .workInProgress(from.workInProgress())
                .milestone(from.milestone())
                .mergeWhenPipelineSucceeds(from.mergeWhenPipelineSucceeds())
                .mergeStatus(from.mergeStatus())
                .detailedMergeStatus(from.detailedMergeStatus())
                .mergeAfter(from.mergeAfter())
                .sha(from.sha())
                .mergeCommitSha(from.mergeCommitSha())
                .squashCommitSha(from.squashCommitSha())
                .discussionLocked(from.discussionLocked())
                .shouldRemoveSourceBranch(from.shouldRemoveSourceBranch())
                .forceRemoveSourceBranch(from.forceRemoveSourceBranch())
                .preparedAt(from.preparedAt())
                .allowCollaboration(from.allowCollaboration())
                .allowMaintainerToPush(from.allowMaintainerToPush())
                .reference(from.reference())
                .references(from.references())
                .webUrl(from.webUrl())
                .timeStats(from.timeStats())
                .squash(from.squash())
                .squashOnMerge(from.squashOnMerge())
                .taskCompletionStatus(from.taskCompletionStatus())
                .hasConflicts(from.hasConflicts())
                .blockingDiscussionsResolved(from.blockingDiscussionsResolved())
                .approvalsBeforeMerge(from.approvalsBeforeMerge());
    }

    public GitLabMergeRequestBasicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestBasicBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestBasicBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestBasicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestBasicBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestBasicBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestBasicBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestBasicBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergedBy(final GitLabUserBasic mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergeUser(final GitLabUserBasic mergeUser) {
        this.mergeUser = mergeUser;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitLabMergeRequestBasicBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabMergeRequestBasicBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabMergeRequestBasicBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabMergeRequestBasicBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabMergeRequestBasicBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabMergeRequestBasicBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabMergeRequestBasicBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabMergeRequestBasicBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabMergeRequestBasicBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabMergeRequestBasicBuilder author(final GitLabMergeRequestAuthor author) {
        this.author = author;
        return this;
    }

    public GitLabMergeRequestBasicBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabMergeRequestBasicBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabMergeRequestBasicBuilder reviewers(final List<GitLabUserBasic> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitLabMergeRequestBasicBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabMergeRequestBasicBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabMergeRequestBasicBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabMergeRequestBasicBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabMergeRequestBasicBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabMergeRequestBasicBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabMergeRequestBasicBuilder workInProgress(final Boolean workInProgress) {
        this.workInProgress = workInProgress;
        return this;
    }

    public GitLabMergeRequestBasicBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabMergeRequestBasicBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabMergeRequestBasicBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabMergeRequestBasicBuilder mergeCommitSha(final String mergeCommitSha) {
        this.mergeCommitSha = mergeCommitSha;
        return this;
    }

    public GitLabMergeRequestBasicBuilder squashCommitSha(final String squashCommitSha) {
        this.squashCommitSha = squashCommitSha;
        return this;
    }

    public GitLabMergeRequestBasicBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabMergeRequestBasicBuilder shouldRemoveSourceBranch(final Boolean shouldRemoveSourceBranch) {
        this.shouldRemoveSourceBranch = shouldRemoveSourceBranch;
        return this;
    }

    public GitLabMergeRequestBasicBuilder forceRemoveSourceBranch(final Boolean forceRemoveSourceBranch) {
        this.forceRemoveSourceBranch = forceRemoveSourceBranch;
        return this;
    }

    public GitLabMergeRequestBasicBuilder preparedAt(final Instant preparedAt) {
        this.preparedAt = preparedAt;
        return this;
    }

    public GitLabMergeRequestBasicBuilder allowCollaboration(final Boolean allowCollaboration) {
        this.allowCollaboration = allowCollaboration;
        return this;
    }

    public GitLabMergeRequestBasicBuilder allowMaintainerToPush(final Boolean allowMaintainerToPush) {
        this.allowMaintainerToPush = allowMaintainerToPush;
        return this;
    }

    public GitLabMergeRequestBasicBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabMergeRequestBasicBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabMergeRequestBasicBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMergeRequestBasicBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabMergeRequestBasicBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabMergeRequestBasicBuilder squashOnMerge(final Boolean squashOnMerge) {
        this.squashOnMerge = squashOnMerge;
        return this;
    }

    public GitLabMergeRequestBasicBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabMergeRequestBasicBuilder hasConflicts(final Boolean hasConflicts) {
        this.hasConflicts = hasConflicts;
        return this;
    }

    public GitLabMergeRequestBasicBuilder blockingDiscussionsResolved(final Boolean blockingDiscussionsResolved) {
        this.blockingDiscussionsResolved = blockingDiscussionsResolved;
        return this;
    }

    public GitLabMergeRequestBasicBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabMergeRequestBasic build() {
        return new GitLabMergeRequestBasic(id, iid, projectId, title, description, state, createdAt, updatedAt, mergedBy, mergeUser, mergedAt, closedBy, closedAt, titleHtml, descriptionHtml, targetBranch, sourceBranch, userNotesCount, upvotes, downvotes, author, assignees, assignee, reviewers, sourceProjectId, targetProjectId, labels, draft, imported, importedFrom, workInProgress, milestone, mergeWhenPipelineSucceeds, mergeStatus, detailedMergeStatus, mergeAfter, sha, mergeCommitSha, squashCommitSha, discussionLocked, shouldRemoveSourceBranch, forceRemoveSourceBranch, preparedAt, allowCollaboration, allowMaintainerToPush, reference, references, webUrl, timeStats, squash, squashOnMerge, taskCompletionStatus, hasConflicts, blockingDiscussionsResolved, approvalsBeforeMerge);
    }
}
