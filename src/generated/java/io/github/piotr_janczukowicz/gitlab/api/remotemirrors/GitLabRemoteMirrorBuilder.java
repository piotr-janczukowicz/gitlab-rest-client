package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabRemoteMirrorBuilder {

    private Long id;
    private Boolean enabled;
    private String url;
    private GitLabRemoteMirrorUpdateStatus updateStatus;
    private Instant lastUpdateAt;
    private Instant lastUpdateStartedAt;
    private Instant lastSuccessfulUpdateAt;
    private String lastError;
    private Boolean onlyProtectedBranches;
    private Boolean keepDivergentRefs;
    private GitLabRemoteMirrorAuthMethod authMethod;
    private List<GitLabMirrorHostKey> hostKeys;
    private String mirrorBranchRegex;

    private GitLabRemoteMirrorBuilder() {}

    public static GitLabRemoteMirrorBuilder builder() {
        return new GitLabRemoteMirrorBuilder();
    }

    public static GitLabRemoteMirrorBuilder builder(final GitLabRemoteMirror from) {
        return new GitLabRemoteMirrorBuilder()
                .id(from.id())
                .enabled(from.enabled())
                .url(from.url())
                .updateStatus(from.updateStatus())
                .lastUpdateAt(from.lastUpdateAt())
                .lastUpdateStartedAt(from.lastUpdateStartedAt())
                .lastSuccessfulUpdateAt(from.lastSuccessfulUpdateAt())
                .lastError(from.lastError())
                .onlyProtectedBranches(from.onlyProtectedBranches())
                .keepDivergentRefs(from.keepDivergentRefs())
                .authMethod(from.authMethod())
                .hostKeys(from.hostKeys())
                .mirrorBranchRegex(from.mirrorBranchRegex());
    }

    public GitLabRemoteMirrorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabRemoteMirrorBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabRemoteMirrorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabRemoteMirrorBuilder updateStatus(final GitLabRemoteMirrorUpdateStatus updateStatus) {
        this.updateStatus = updateStatus;
        return this;
    }

    public GitLabRemoteMirrorBuilder lastUpdateAt(final Instant lastUpdateAt) {
        this.lastUpdateAt = lastUpdateAt;
        return this;
    }

    public GitLabRemoteMirrorBuilder lastUpdateStartedAt(final Instant lastUpdateStartedAt) {
        this.lastUpdateStartedAt = lastUpdateStartedAt;
        return this;
    }

    public GitLabRemoteMirrorBuilder lastSuccessfulUpdateAt(final Instant lastSuccessfulUpdateAt) {
        this.lastSuccessfulUpdateAt = lastSuccessfulUpdateAt;
        return this;
    }

    public GitLabRemoteMirrorBuilder lastError(final String lastError) {
        this.lastError = lastError;
        return this;
    }

    public GitLabRemoteMirrorBuilder onlyProtectedBranches(final Boolean onlyProtectedBranches) {
        this.onlyProtectedBranches = onlyProtectedBranches;
        return this;
    }

    public GitLabRemoteMirrorBuilder keepDivergentRefs(final Boolean keepDivergentRefs) {
        this.keepDivergentRefs = keepDivergentRefs;
        return this;
    }

    public GitLabRemoteMirrorBuilder authMethod(final GitLabRemoteMirrorAuthMethod authMethod) {
        this.authMethod = authMethod;
        return this;
    }

    public GitLabRemoteMirrorBuilder hostKeys(final List<GitLabMirrorHostKey> hostKeys) {
        this.hostKeys = hostKeys;
        return this;
    }

    public GitLabRemoteMirrorBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabRemoteMirror build() {
        return new GitLabRemoteMirror(id, enabled, url, updateStatus, lastUpdateAt, lastUpdateStartedAt, lastSuccessfulUpdateAt, lastError, onlyProtectedBranches, keepDivergentRefs, authMethod, hostKeys, mirrorBranchRegex);
    }
}
