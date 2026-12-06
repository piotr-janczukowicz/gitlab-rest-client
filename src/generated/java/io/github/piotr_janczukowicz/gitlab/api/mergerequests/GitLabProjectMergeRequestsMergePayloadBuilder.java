package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestsMergePayloadBuilder {

    private String mergeCommitMessage;
    private String squashCommitMessage;
    private Boolean shouldRemoveSourceBranch;
    private Boolean mergeWhenPipelineSucceeds;
    private Boolean autoMerge;
    private String sha;
    private Boolean squash;
    private Boolean skipMergeTrain;

    private GitLabProjectMergeRequestsMergePayloadBuilder() {}

    public static GitLabProjectMergeRequestsMergePayloadBuilder builder() {
        return new GitLabProjectMergeRequestsMergePayloadBuilder();
    }

    public static GitLabProjectMergeRequestsMergePayloadBuilder builder(final GitLabProjectMergeRequestsMergePayload from) {
        return new GitLabProjectMergeRequestsMergePayloadBuilder()
                .mergeCommitMessage(from.mergeCommitMessage())
                .squashCommitMessage(from.squashCommitMessage())
                .shouldRemoveSourceBranch(from.shouldRemoveSourceBranch())
                .mergeWhenPipelineSucceeds(from.mergeWhenPipelineSucceeds())
                .autoMerge(from.autoMerge())
                .sha(from.sha())
                .squash(from.squash())
                .skipMergeTrain(from.skipMergeTrain());
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder mergeCommitMessage(final String mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder squashCommitMessage(final String squashCommitMessage) {
        this.squashCommitMessage = squashCommitMessage;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder shouldRemoveSourceBranch(final Boolean shouldRemoveSourceBranch) {
        this.shouldRemoveSourceBranch = shouldRemoveSourceBranch;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder mergeWhenPipelineSucceeds(final Boolean mergeWhenPipelineSucceeds) {
        this.mergeWhenPipelineSucceeds = mergeWhenPipelineSucceeds;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder autoMerge(final Boolean autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder squash(final Boolean squash) {
        this.squash = squash;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayloadBuilder skipMergeTrain(final Boolean skipMergeTrain) {
        this.skipMergeTrain = skipMergeTrain;
        return this;
    }

    public GitLabProjectMergeRequestsMergePayload build() {
        return new GitLabProjectMergeRequestsMergePayload(mergeCommitMessage, squashCommitMessage, shouldRemoveSourceBranch, mergeWhenPipelineSucceeds, autoMerge, sha, squash, skipMergeTrain);
    }
}
