package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPullMirroringUpdatePayloadBuilder {

    private Boolean enabled;
    private String url;
    private String authUser;
    private String authPassword;
    private Boolean mirrorTriggerBuilds;
    private Boolean onlyMirrorProtectedBranches;
    private Boolean mirrorOverwritesDivergedBranches;
    private String mirrorBranchRegex;

    private GitLabProjectPullMirroringUpdatePayloadBuilder() {}

    public static GitLabProjectPullMirroringUpdatePayloadBuilder builder() {
        return new GitLabProjectPullMirroringUpdatePayloadBuilder();
    }

    public static GitLabProjectPullMirroringUpdatePayloadBuilder builder(final GitLabProjectPullMirroringUpdatePayload from) {
        return new GitLabProjectPullMirroringUpdatePayloadBuilder()
                .enabled(from.enabled())
                .url(from.url())
                .authUser(from.authUser())
                .authPassword(from.authPassword())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .onlyMirrorProtectedBranches(from.onlyMirrorProtectedBranches())
                .mirrorOverwritesDivergedBranches(from.mirrorOverwritesDivergedBranches())
                .mirrorBranchRegex(from.mirrorBranchRegex());
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder authUser(final String authUser) {
        this.authUser = authUser;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder authPassword(final String authPassword) {
        this.authPassword = authPassword;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder onlyMirrorProtectedBranches(final Boolean onlyMirrorProtectedBranches) {
        this.onlyMirrorProtectedBranches = onlyMirrorProtectedBranches;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder mirrorOverwritesDivergedBranches(final Boolean mirrorOverwritesDivergedBranches) {
        this.mirrorOverwritesDivergedBranches = mirrorOverwritesDivergedBranches;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayloadBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabProjectPullMirroringUpdatePayload build() {
        return new GitLabProjectPullMirroringUpdatePayload(enabled, url, authUser, authPassword, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches, mirrorBranchRegex);
    }
}
