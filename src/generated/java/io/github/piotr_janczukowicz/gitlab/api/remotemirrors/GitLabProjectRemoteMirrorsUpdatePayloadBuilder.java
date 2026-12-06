package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRemoteMirrorsUpdatePayloadBuilder {

    private Boolean enabled;
    private GitLabRemoteMirrorAuthMethod authMethod;
    private Boolean keepDivergentRefs;
    private Boolean onlyProtectedBranches;
    private String mirrorBranchRegex;
    private List<String> hostKeys;

    private GitLabProjectRemoteMirrorsUpdatePayloadBuilder() {}

    public static GitLabProjectRemoteMirrorsUpdatePayloadBuilder builder() {
        return new GitLabProjectRemoteMirrorsUpdatePayloadBuilder();
    }

    public static GitLabProjectRemoteMirrorsUpdatePayloadBuilder builder(final GitLabProjectRemoteMirrorsUpdatePayload from) {
        return new GitLabProjectRemoteMirrorsUpdatePayloadBuilder()
                .enabled(from.enabled())
                .authMethod(from.authMethod())
                .keepDivergentRefs(from.keepDivergentRefs())
                .onlyProtectedBranches(from.onlyProtectedBranches())
                .mirrorBranchRegex(from.mirrorBranchRegex())
                .hostKeys(from.hostKeys());
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder authMethod(final GitLabRemoteMirrorAuthMethod authMethod) {
        this.authMethod = authMethod;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder keepDivergentRefs(final Boolean keepDivergentRefs) {
        this.keepDivergentRefs = keepDivergentRefs;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder onlyProtectedBranches(final Boolean onlyProtectedBranches) {
        this.onlyProtectedBranches = onlyProtectedBranches;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayloadBuilder hostKeys(final List<String> hostKeys) {
        this.hostKeys = hostKeys;
        return this;
    }

    public GitLabProjectRemoteMirrorsUpdatePayload build() {
        return new GitLabProjectRemoteMirrorsUpdatePayload(enabled, authMethod, keepDivergentRefs, onlyProtectedBranches, mirrorBranchRegex, hostKeys);
    }
}
