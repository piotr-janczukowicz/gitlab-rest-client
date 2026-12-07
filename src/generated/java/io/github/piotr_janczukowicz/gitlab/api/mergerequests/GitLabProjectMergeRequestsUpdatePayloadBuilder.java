package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestsUpdatePayloadBuilder {

    private String title;
    private String targetBranch;
    private GitLabProjectMergeRequestsUpdateStateEvent stateEvent;
    private Boolean discussionLocked;
    private Integer lockVersion;
    private Long assigneeId;
    private List<Long> assigneeIds;
    private List<Long> reviewerIds;
    private String description;
    private List<String> labels;
    private List<String> addLabels;
    private List<String> removeLabels;
    private Long milestoneId;
    private String milestone;
    private Boolean removeSourceBranch;
    private Boolean allowCollaboration;
    private Boolean allowMaintainerToPush;
    private Boolean squash;
    private Instant mergeAfter;
    private Integer approvalsBeforeMerge;

    private GitLabProjectMergeRequestsUpdatePayloadBuilder() {}

    public static GitLabProjectMergeRequestsUpdatePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsUpdatePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsUpdatePayloadBuilder builder(final GitLabProjectMergeRequestsUpdatePayload from) {
        return new GitLabProjectMergeRequestsUpdatePayloadBuilder()
                .title(from.title())
                .targetBranch(from.targetBranch())
                .stateEvent(from.stateEvent())
                .discussionLocked(from.discussionLocked())
                .lockVersion(from.lockVersion())
                .assigneeId(from.assigneeId())
                .assigneeIds(from.assigneeIds())
                .reviewerIds(from.reviewerIds())
                .description(from.description())
                .labels(from.labels())
                .addLabels(from.addLabels())
                .removeLabels(from.removeLabels())
                .milestoneId(from.milestoneId())
                .milestone(from.milestone())
                .removeSourceBranch(from.removeSourceBranch())
                .allowCollaboration(from.allowCollaboration())
                .allowMaintainerToPush(from.allowMaintainerToPush())
                .squash(from.squash())
                .mergeAfter(from.mergeAfter())
                .approvalsBeforeMerge(from.approvalsBeforeMerge());
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder stateEvent(final GitLabProjectMergeRequestsUpdateStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder discussionLocked(final Boolean discussionLocked) {
        this.discussionLocked = discussionLocked;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder reviewerIds(final List<Long> reviewerIds) {
        this.reviewerIds = reviewerIds;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder removeSourceBranch(final Boolean removeSourceBranch) {
        this.removeSourceBranch = removeSourceBranch;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder allowCollaboration(final Boolean allowCollaboration) {
        this.allowCollaboration = allowCollaboration;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder allowMaintainerToPush(final Boolean allowMaintainerToPush) {
        this.allowMaintainerToPush = allowMaintainerToPush;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectMergeRequestsUpdatePayload build() {
        return new GitLabProjectMergeRequestsUpdatePayload(title, targetBranch, stateEvent, discussionLocked, lockVersion, assigneeId, assigneeIds, reviewerIds, description, labels, addLabels, removeLabels, milestoneId, milestone, removeSourceBranch, allowCollaboration, allowMaintainerToPush, squash, mergeAfter, approvalsBeforeMerge);
    }
}
