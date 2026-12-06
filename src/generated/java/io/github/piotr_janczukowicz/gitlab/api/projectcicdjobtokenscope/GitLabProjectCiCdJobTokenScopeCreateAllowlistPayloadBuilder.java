package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder {

    private long targetProjectId;

    private GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder() {}

    public static GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder builder() {
        return new GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder();
    }

    public static GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder builder(final GitLabProjectCiCdJobTokenScopeCreateAllowlistPayload from) {
        return new GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder()
                .targetProjectId(from.targetProjectId());
    }

    public GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder targetProjectId(final long targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabProjectCiCdJobTokenScopeCreateAllowlistPayload build() {
        return new GitLabProjectCiCdJobTokenScopeCreateAllowlistPayload(targetProjectId);
    }
}
