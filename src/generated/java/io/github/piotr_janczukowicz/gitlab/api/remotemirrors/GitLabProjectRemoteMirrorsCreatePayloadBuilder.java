package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRemoteMirrorsCreatePayloadBuilder {

    private String url;
    private Boolean enabled;
    private GitLabRemoteMirrorAuthMethod authMethod;
    private Boolean keepDivergentRefs;
    private Boolean onlyProtectedBranches;
    private String mirrorBranchRegex;
    private List<String> hostKeys;

    private GitLabProjectRemoteMirrorsCreatePayloadBuilder() {}

    public static GitLabProjectRemoteMirrorsCreatePayloadBuilder builder() {
        return new GitLabProjectRemoteMirrorsCreatePayloadBuilder();
    }

    public static GitLabProjectRemoteMirrorsCreatePayloadBuilder builder(final GitLabProjectRemoteMirrorsCreatePayload from) {
        return new GitLabProjectRemoteMirrorsCreatePayloadBuilder()
                .url(from.url())
                .enabled(from.enabled())
                .authMethod(from.authMethod())
                .keepDivergentRefs(from.keepDivergentRefs())
                .onlyProtectedBranches(from.onlyProtectedBranches())
                .mirrorBranchRegex(from.mirrorBranchRegex())
                .hostKeys(from.hostKeys());
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder authMethod(final GitLabRemoteMirrorAuthMethod authMethod) {
        this.authMethod = authMethod;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder keepDivergentRefs(final Boolean keepDivergentRefs) {
        this.keepDivergentRefs = keepDivergentRefs;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder onlyProtectedBranches(final Boolean onlyProtectedBranches) {
        this.onlyProtectedBranches = onlyProtectedBranches;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder mirrorBranchRegex(final String mirrorBranchRegex) {
        this.mirrorBranchRegex = mirrorBranchRegex;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayloadBuilder hostKeys(final List<String> hostKeys) {
        this.hostKeys = hostKeys;
        return this;
    }

    public GitLabProjectRemoteMirrorsCreatePayload build() {
        return new GitLabProjectRemoteMirrorsCreatePayload(url, enabled, authMethod, keepDivergentRefs, onlyProtectedBranches, mirrorBranchRegex, hostKeys);
    }
}
