package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPullMirroringCreatePayloadBuilder {

    private String action;
    private Integer pullRequestNumber;
    private String pullRequestHeadRef;
    private String pullRequestHeadSha;
    private String pullRequestHeadRepoFullName;
    private String pullRequestBaseRef;
    private String pullRequestBaseSha;
    private String pullRequestBaseRepoFullName;
    private Boolean force;

    private GitLabProjectPullMirroringCreatePayloadBuilder() {}

    public static GitLabProjectPullMirroringCreatePayloadBuilder builder() {
        return new GitLabProjectPullMirroringCreatePayloadBuilder();
    }

    public static GitLabProjectPullMirroringCreatePayloadBuilder builder(final GitLabProjectPullMirroringCreatePayload from) {
        return new GitLabProjectPullMirroringCreatePayloadBuilder()
                .action(from.action())
                .pullRequestNumber(from.pullRequestNumber())
                .pullRequestHeadRef(from.pullRequestHeadRef())
                .pullRequestHeadSha(from.pullRequestHeadSha())
                .pullRequestHeadRepoFullName(from.pullRequestHeadRepoFullName())
                .pullRequestBaseRef(from.pullRequestBaseRef())
                .pullRequestBaseSha(from.pullRequestBaseSha())
                .pullRequestBaseRepoFullName(from.pullRequestBaseRepoFullName())
                .force(from.force());
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestNumber(final Integer pullRequestNumber) {
        this.pullRequestNumber = pullRequestNumber;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestHeadRef(final String pullRequestHeadRef) {
        this.pullRequestHeadRef = pullRequestHeadRef;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestHeadSha(final String pullRequestHeadSha) {
        this.pullRequestHeadSha = pullRequestHeadSha;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestHeadRepoFullName(final String pullRequestHeadRepoFullName) {
        this.pullRequestHeadRepoFullName = pullRequestHeadRepoFullName;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestBaseRef(final String pullRequestBaseRef) {
        this.pullRequestBaseRef = pullRequestBaseRef;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestBaseSha(final String pullRequestBaseSha) {
        this.pullRequestBaseSha = pullRequestBaseSha;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder pullRequestBaseRepoFullName(final String pullRequestBaseRepoFullName) {
        this.pullRequestBaseRepoFullName = pullRequestBaseRepoFullName;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitLabProjectPullMirroringCreatePayload build() {
        return new GitLabProjectPullMirroringCreatePayload(action, pullRequestNumber, pullRequestHeadRef, pullRequestHeadSha, pullRequestHeadRepoFullName, pullRequestBaseRef, pullRequestBaseSha, pullRequestBaseRepoFullName, force);
    }
}
