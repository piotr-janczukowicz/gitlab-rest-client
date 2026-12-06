package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabMergeRequestDiffFullBuilder {

    private Long id;
    private String headCommitSha;
    private String baseCommitSha;
    private String startCommitSha;
    private Instant createdAt;
    private Long mergeRequestId;
    private String state;
    private String realSize;
    private String patchIdSha;
    private List<GitLabCommit> commits;
    private List<GitLabDiff> diffs;

    private GitLabMergeRequestDiffFullBuilder() {}

    public static GitLabMergeRequestDiffFullBuilder builder() {
        return new GitLabMergeRequestDiffFullBuilder();
    }

    public static GitLabMergeRequestDiffFullBuilder builder(final GitLabMergeRequestDiffFull from) {
        return new GitLabMergeRequestDiffFullBuilder()
                .id(from.id())
                .headCommitSha(from.headCommitSha())
                .baseCommitSha(from.baseCommitSha())
                .startCommitSha(from.startCommitSha())
                .createdAt(from.createdAt())
                .mergeRequestId(from.mergeRequestId())
                .state(from.state())
                .realSize(from.realSize())
                .patchIdSha(from.patchIdSha())
                .commits(from.commits())
                .diffs(from.diffs());
    }

    public GitLabMergeRequestDiffFullBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder headCommitSha(final String headCommitSha) {
        this.headCommitSha = headCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder baseCommitSha(final String baseCommitSha) {
        this.baseCommitSha = baseCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder startCommitSha(final String startCommitSha) {
        this.startCommitSha = startCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder realSize(final String realSize) {
        this.realSize = realSize;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder patchIdSha(final String patchIdSha) {
        this.patchIdSha = patchIdSha;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder commits(final List<GitLabCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitLabMergeRequestDiffFullBuilder diffs(final List<GitLabDiff> diffs) {
        this.diffs = diffs;
        return this;
    }

    public GitLabMergeRequestDiffFull build() {
        return new GitLabMergeRequestDiffFull(id, headCommitSha, baseCommitSha, startCommitSha, createdAt, mergeRequestId, state, realSize, patchIdSha, commits, diffs);
    }
}
