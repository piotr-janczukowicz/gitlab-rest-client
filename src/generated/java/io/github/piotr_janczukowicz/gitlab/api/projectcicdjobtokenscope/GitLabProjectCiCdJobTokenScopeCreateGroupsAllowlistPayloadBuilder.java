package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder {

    private long targetGroupId;

    private GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder() {}

    public static GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder builder() {
        return new GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder();
    }

    public static GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder builder(final GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload from) {
        return new GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder()
                .targetGroupId(from.targetGroupId());
    }

    public GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder targetGroupId(final long targetGroupId) {
        this.targetGroupId = targetGroupId;
        return this;
    }

    public GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload build() {
        return new GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload(targetGroupId);
    }
}
