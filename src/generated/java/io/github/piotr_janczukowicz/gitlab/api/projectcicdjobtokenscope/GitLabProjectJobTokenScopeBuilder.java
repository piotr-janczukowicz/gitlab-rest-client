package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectJobTokenScopeBuilder {

    private Boolean inboundEnabled;
    private Boolean outboundEnabled;

    private GitLabProjectJobTokenScopeBuilder() {}

    public static GitLabProjectJobTokenScopeBuilder builder() {
        return new GitLabProjectJobTokenScopeBuilder();
    }

    public static GitLabProjectJobTokenScopeBuilder builder(final GitLabProjectJobTokenScope from) {
        return new GitLabProjectJobTokenScopeBuilder()
                .inboundEnabled(from.inboundEnabled())
                .outboundEnabled(from.outboundEnabled());
    }

    public GitLabProjectJobTokenScopeBuilder inboundEnabled(final Boolean inboundEnabled) {
        this.inboundEnabled = inboundEnabled;
        return this;
    }

    public GitLabProjectJobTokenScopeBuilder outboundEnabled(final Boolean outboundEnabled) {
        this.outboundEnabled = outboundEnabled;
        return this;
    }

    public GitLabProjectJobTokenScope build() {
        return new GitLabProjectJobTokenScope(inboundEnabled, outboundEnabled);
    }
}
