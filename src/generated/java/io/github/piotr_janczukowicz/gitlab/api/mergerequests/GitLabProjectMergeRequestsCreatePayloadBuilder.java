package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestsCreatePayloadBuilder {

    private String title;
    private String sourceBranch;
    private String targetBranch;
    private Long targetProjectId;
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

    private GitLabProjectMergeRequestsCreatePayloadBuilder() {}

    public static GitLabProjectMergeRequestsCreatePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsCreatePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsCreatePayloadBuilder builder(final GitLabProjectMergeRequestsCreatePayload from) {
        return new GitLabProjectMergeRequestsCreatePayloadBuilder()
                .title(from.title())
                .sourceBranch(from.sourceBranch())
                .targetBranch(from.targetBranch())
                .targetProjectId(from.targetProjectId())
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

    public GitLabProjectMergeRequestsCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder targetProjectId(final Long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder assigneeIds(final List<Long> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder reviewerIds(final List<Long> reviewerIds) {
        this.reviewerIds = reviewerIds;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder removeSourceBranch(final Boolean removeSourceBranch) {
        this.removeSourceBranch = removeSourceBranch;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder allowCollaboration(final Boolean allowCollaboration) {
        this.allowCollaboration = allowCollaboration;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder allowMaintainerToPush(final Boolean allowMaintainerToPush) {
        this.allowMaintainerToPush = allowMaintainerToPush;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder mergeAfter(final Instant mergeAfter) {
        this.mergeAfter = mergeAfter;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayloadBuilder approvalsBeforeMerge(final Integer approvalsBeforeMerge) {
        this.approvalsBeforeMerge = approvalsBeforeMerge;
        return this;
    }

    public GitLabProjectMergeRequestsCreatePayload build() {
        return new GitLabProjectMergeRequestsCreatePayload(title, sourceBranch, targetBranch, targetProjectId, assigneeId, assigneeIds, reviewerIds, description, labels, addLabels, removeLabels, milestoneId, milestone, removeSourceBranch, allowCollaboration, allowMaintainerToPush, squash, mergeAfter, approvalsBeforeMerge);
    }
}
