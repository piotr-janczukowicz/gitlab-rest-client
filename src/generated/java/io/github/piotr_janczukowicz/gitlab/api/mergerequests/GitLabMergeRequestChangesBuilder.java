package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipeline;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiffRefs;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableTimeStats;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestAuthor;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTaskCompletionStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestChangesBuilder {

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
    private Boolean subscribed;
    private String changesCount;
    private Instant latestBuildStartedAt;
    private Instant latestBuildFinishedAt;
    private Instant firstDeployedToProductionAt;
    private GitLabCiPipelineBasic pipeline;
    private GitLabCiPipeline headPipeline;
    private GitLabDiffRefs diffRefs;
    private String mergeError;
    private Boolean rebaseInProgress;
    private Integer divergedCommitsCount;
    private Boolean firstContribution;
    private Integer lockVersion;
    private GitLabMergeRequestChangesUser user;
    private List<GitLabDiff> changes;
    private Boolean overflow;

    private GitLabMergeRequestChangesBuilder() {}

    public static GitLabMergeRequestChangesBuilder builder() {
        return new GitLabMergeRequestChangesBuilder();
    }

    public static GitLabMergeRequestChangesBuilder builder(final GitLabMergeRequestChanges from) {
        return new GitLabMergeRequestChangesBuilder()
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
                .approvalsBeforeMerge(from.approvalsBeforeMerge())
                .subscribed(from.subscribed())
                .changesCount(from.changesCount())
                .latestBuildStartedAt(from.latestBuildStartedAt())
                .latestBuildFinishedAt(from.latestBuildFinishedAt())
                .firstDeployedToProductionAt(from.firstDeployedToProductionAt())
                .pipeline(from.pipeline())
                .headPipeline(from.headPipeline())
                .diffRefs(from.diffRefs())
                .mergeError(from.mergeError())
                .rebaseInProgress(from.rebaseInProgress())
                .divergedCommitsCount(from.divergedCommitsCount())
                .firstContribution(from.firstContribution())
                .lockVersion(from.lockVersion())
                .user(from.user())
                .changes(from.changes())
                .overflow(from.overflow());
    }

    public GitLabMergeRequestChangesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestChangesBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestChangesBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestChangesBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestChangesBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestChangesBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestChangesBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergedBy(final GitLabUserBasic mergedBy) {
        this.mergedBy = mergedBy;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeUser(final GitLabUserBasic mergeUser) {
        this.mergeUser = mergeUser;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder closedBy(final GitLabUserBasic closedBy) {
        this.closedBy = closedBy;
        return this;
    }

    public GitLabMergeRequestChangesBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabMergeRequestChangesBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabMergeRequestChangesBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabMergeRequestChangesBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabMergeRequestChangesBuilder userNotesCount(final Integer userNotesCount) {
        this.userNotesCount = userNotesCount;
        return this;
    }

    public GitLabMergeRequestChangesBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabMergeRequestChangesBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabMergeRequestChangesBuilder author(final GitLabMergeRequestAuthor author) {
        this.author = author;
        return this;
    }

    public GitLabMergeRequestChangesBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabMergeRequestChangesBuilder assignee(final GitLabUserBasic assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitLabMergeRequestChangesBuilder reviewers(final List<GitLabUserBasic> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitLabMergeRequestChangesBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabMergeRequestChangesBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabMergeRequestChangesBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabMergeRequestChangesBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabMergeRequestChangesBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabMergeRequestChangesBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabMergeRequestChangesBuilder workInProgress(final Boolean workInProgress) {
        this.workInProgress = workInProgress;
        return this;
    }

    public GitLabMergeRequestChangesBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabMergeRequestChangesBuilder detailedMergeStatus(final String detailedMergeStatus) {
        this.detailedMergeStatus = detailedMergeStatus;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabMergeRequestChangesBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeCommitSha(final String mergeCommitSha) {
        this.mergeCommitSha = mergeCommitSha;
        return this;
    }

    public GitLabMergeRequestChangesBuilder squashCommitSha(final String squashCommitSha) {
        this.squashCommitSha = squashCommitSha;
        return this;
    }

    public GitLabMergeRequestChangesBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabMergeRequestChangesBuilder shouldRemoveSourceBranch(final Boolean shouldRemoveSourceBranch) {
        this.shouldRemoveSourceBranch = shouldRemoveSourceBranch;
        return this;
    }

    public GitLabMergeRequestChangesBuilder forceRemoveSourceBranch(final Boolean forceRemoveSourceBranch) {
        this.forceRemoveSourceBranch = forceRemoveSourceBranch;
        return this;
    }

    public GitLabMergeRequestChangesBuilder preparedAt(final Instant preparedAt) {
        this.preparedAt = preparedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder allowCollaboration(final Boolean allowCollaboration) {
        this.allowCollaboration = allowCollaboration;
        return this;
    }

    public GitLabMergeRequestChangesBuilder allowMaintainerToPush(final Boolean allowMaintainerToPush) {
        this.allowMaintainerToPush = allowMaintainerToPush;
        return this;
    }

    public GitLabMergeRequestChangesBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabMergeRequestChangesBuilder references(final GitLabIssuableReferences references) {
        this.references = references;
        return this;
    }

    public GitLabMergeRequestChangesBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMergeRequestChangesBuilder timeStats(final GitLabIssuableTimeStats timeStats) {
        this.timeStats = timeStats;
        return this;
    }

    public GitLabMergeRequestChangesBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabMergeRequestChangesBuilder squashOnMerge(final Boolean squashOnMerge) {
        this.squashOnMerge = squashOnMerge;
        return this;
    }

    public GitLabMergeRequestChangesBuilder taskCompletionStatus(final GitLabTaskCompletionStatus taskCompletionStatus) {
        this.taskCompletionStatus = taskCompletionStatus;
        return this;
    }

    public GitLabMergeRequestChangesBuilder hasConflicts(final Boolean hasConflicts) {
        this.hasConflicts = hasConflicts;
        return this;
    }

    public GitLabMergeRequestChangesBuilder blockingDiscussionsResolved(final Boolean blockingDiscussionsResolved) {
        this.blockingDiscussionsResolved = blockingDiscussionsResolved;
        return this;
    }

    public GitLabMergeRequestChangesBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabMergeRequestChangesBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabMergeRequestChangesBuilder changesCount(final String changesCount) {
        this.changesCount = changesCount;
        return this;
    }

    public GitLabMergeRequestChangesBuilder latestBuildStartedAt(final Instant latestBuildStartedAt) {
        this.latestBuildStartedAt = latestBuildStartedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder latestBuildFinishedAt(final Instant latestBuildFinishedAt) {
        this.latestBuildFinishedAt = latestBuildFinishedAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder firstDeployedToProductionAt(final Instant firstDeployedToProductionAt) {
        this.firstDeployedToProductionAt = firstDeployedToProductionAt;
        return this;
    }

    public GitLabMergeRequestChangesBuilder pipeline(final GitLabCiPipelineBasic pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabMergeRequestChangesBuilder headPipeline(final GitLabCiPipeline headPipeline) {
        this.headPipeline = headPipeline;
        return this;
    }

    public GitLabMergeRequestChangesBuilder diffRefs(final GitLabDiffRefs diffRefs) {
        this.diffRefs = diffRefs;
        return this;
    }

    public GitLabMergeRequestChangesBuilder mergeError(final String mergeError) {
        this.mergeError = mergeError;
        return this;
    }

    public GitLabMergeRequestChangesBuilder rebaseInProgress(final Boolean rebaseInProgress) {
        this.rebaseInProgress = rebaseInProgress;
        return this;
    }

    public GitLabMergeRequestChangesBuilder divergedCommitsCount(final Integer divergedCommitsCount) {
        this.divergedCommitsCount = divergedCommitsCount;
        return this;
    }

    public GitLabMergeRequestChangesBuilder firstContribution(final Boolean firstContribution) {
        this.firstContribution = firstContribution;
        return this;
    }

    public GitLabMergeRequestChangesBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabMergeRequestChangesBuilder user(final GitLabMergeRequestChangesUser user) {
        this.user = user;
        return this;
    }

    public GitLabMergeRequestChangesBuilder changes(final List<GitLabDiff> changes) {
        this.changes = changes;
        return this;
    }

    public GitLabMergeRequestChangesBuilder overflow(final Boolean overflow) {
        this.overflow = overflow;
        return this;
    }

    public GitLabMergeRequestChanges build() {
        return new GitLabMergeRequestChanges(id, iid, projectId, title, description, state, createdAt, updatedAt, mergedBy, mergeUser, mergedAt, closedBy, closedAt, titleHtml, descriptionHtml, targetBranch, sourceBranch, userNotesCount, upvotes, downvotes, author, assignees, assignee, reviewers, sourceProjectId, targetProjectId, labels, draft, imported, importedFrom, workInProgress, milestone, mergeWhenPipelineSucceeds, mergeStatus, detailedMergeStatus, mergeAfter, sha, mergeCommitSha, squashCommitSha, discussionLocked, shouldRemoveSourceBranch, forceRemoveSourceBranch, preparedAt, allowCollaboration, allowMaintainerToPush, reference, references, webUrl, timeStats, squash, squashOnMerge, taskCompletionStatus, hasConflicts, blockingDiscussionsResolved, approvalsBeforeMerge, subscribed, changesCount, latestBuildStartedAt, latestBuildFinishedAt, firstDeployedToProductionAt, pipeline, headPipeline, diffRefs, mergeError, rebaseInProgress, divergedCommitsCount, firstContribution, lockVersion, user, changes, overflow);
    }
}
