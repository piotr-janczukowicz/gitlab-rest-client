package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPullMirrorBuilder {

    private Long id;
    private String updateStatus;
    private String url;
    private String lastError;
    private Instant lastUpdateAt;
    private Instant lastUpdateStartedAt;
    private Instant lastSuccessfulUpdateAt;
    private Boolean enabled;
    private Boolean mirrorTriggerBuilds;
    private Boolean onlyMirrorProtectedBranches;
    private Boolean mirrorOverwritesDivergedBranches;
    private String mirrorBranchRegex;

    private GitLabPullMirrorBuilder() {}

    public static GitLabPullMirrorBuilder builder() {
        return new GitLabPullMirrorBuilder();
    }

    public static GitLabPullMirrorBuilder builder(final GitLabPullMirror from) {
        return new GitLabPullMirrorBuilder()
                .id(from.id())
                .updateStatus(from.updateStatus())
                .url(from.url())
                .lastError(from.lastError())
                .lastUpdateAt(from.lastUpdateAt())
                .lastUpdateStartedAt(from.lastUpdateStartedAt())
                .lastSuccessfulUpdateAt(from.lastSuccessfulUpdateAt())
                .enabled(from.enabled())
                .mirrorTriggerBuilds(from.mirrorTriggerBuilds())
                .onlyMirrorProtectedBranches(from.onlyMirrorProtectedBranches())
                .mirrorOverwritesDivergedBranches(from.mirrorOverwritesDivergedBranches())
                .mirrorBranchRegex(from.mirrorBranchRegex());
    }

    public GitLabPullMirrorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPullMirrorBuilder updateStatus(final String updateStatus) {
        this.updateStatus = updateStatus;
        return this;
    }

    public GitLabPullMirrorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabPullMirrorBuilder lastError(final String lastError) {
        this.lastError = lastError;
        return this;
    }

    public GitLabPullMirrorBuilder lastUpdateAt(final Instant lastUpdateAt) {
        this.lastUpdateAt = lastUpdateAt;
        return this;
    }

    public GitLabPullMirrorBuilder lastUpdateStartedAt(final Instant lastUpdateStartedAt) {
        this.lastUpdateStartedAt = lastUpdateStartedAt;
        return this;
    }

    public GitLabPullMirrorBuilder lastSuccessfulUpdateAt(final Instant lastSuccessfulUpdateAt) {
        this.lastSuccessfulUpdateAt = lastSuccessfulUpdateAt;
        return this;
    }

    public GitLabPullMirrorBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabPullMirrorBuilder mirrorTriggerBuilds(final Boolean mirrorTriggerBuilds) {
        this.mirrorTriggerBuilds = mirrorTriggerBuilds;
        return this;
    }

    public GitLabPullMirrorBuilder onlyMirrorProtectedBranches(final Boolean onlyMirrorProtectedBranches) {
        this.onlyMirrorProtectedBranches = onlyMirrorProtectedBranches;
        return this;
    }

    public GitLabPullMirrorBuilder mirrorOverwritesDivergedBranches(final Boolean mirrorOverwritesDivergedBranches) {
        this.mirrorOverwritesDivergedBranches = mirrorOverwritesDivergedBranches;
        return this;
    }

    public GitLabPullMirrorBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabPullMirror build() {
        return new GitLabPullMirror(id, updateStatus, url, lastError, lastUpdateAt, lastUpdateStartedAt, lastSuccessfulUpdateAt, enabled, mirrorTriggerBuilds, onlyMirrorProtectedBranches, mirrorOverwritesDivergedBranches, mirrorBranchRegex);
    }
}
