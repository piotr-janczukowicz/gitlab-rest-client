package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestDiffBuilder {

    private Long id;
    private String headCommitSha;
    private String baseCommitSha;
    private String startCommitSha;
    private Instant createdAt;
    private Long mergeRequestId;
    private String state;
    private String realSize;
    private String patchIdSha;

    private GitLabMergeRequestDiffBuilder() {}

    public static GitLabMergeRequestDiffBuilder builder() {
        return new GitLabMergeRequestDiffBuilder();
    }

    public static GitLabMergeRequestDiffBuilder builder(final GitLabMergeRequestDiff from) {
        return new GitLabMergeRequestDiffBuilder()
                .id(from.id())
                .headCommitSha(from.headCommitSha())
                .baseCommitSha(from.baseCommitSha())
                .startCommitSha(from.startCommitSha())
                .createdAt(from.createdAt())
                .mergeRequestId(from.mergeRequestId())
                .state(from.state())
                .realSize(from.realSize())
                .patchIdSha(from.patchIdSha());
    }

    public GitLabMergeRequestDiffBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestDiffBuilder headCommitSha(final String headCommitSha) {
        this.headCommitSha = headCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffBuilder baseCommitSha(final String baseCommitSha) {
        this.baseCommitSha = baseCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffBuilder startCommitSha(final String startCommitSha) {
        this.startCommitSha = startCommitSha;
        return this;
    }

    public GitLabMergeRequestDiffBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestDiffBuilder mergeRequestId(final Long mergeRequestId) {
        this.mergeRequestId = mergeRequestId;
        return this;
    }

    public GitLabMergeRequestDiffBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestDiffBuilder realSize(final String realSize) {
        this.realSize = realSize;
        return this;
    }

    public GitLabMergeRequestDiffBuilder patchIdSha(final String patchIdSha) {
        this.patchIdSha = patchIdSha;
        return this;
    }

    public GitLabMergeRequestDiff build() {
        return new GitLabMergeRequestDiff(id, headCommitSha, baseCommitSha, startCommitSha, createdAt, mergeRequestId, state, realSize, patchIdSha);
    }
}
