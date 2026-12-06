package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder {

    private boolean enabled;

    private GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder() {}

    public static GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder builder() {
        return new GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder();
    }

    public static GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder builder(final GitLabProjectCiCdJobTokenScopeUpdatePayload from) {
        return new GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder()
                .enabled(from.enabled());
    }

    public GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectCiCdJobTokenScopeUpdatePayload build() {
        return new GitLabProjectCiCdJobTokenScopeUpdatePayload(enabled);
    }
}
