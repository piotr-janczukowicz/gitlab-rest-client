package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAgentDetailBuilder {

    private String userAgent;
    private String ipAddress;
    private Boolean akismetSubmitted;

    private GitLabUserAgentDetailBuilder() {}

    public static GitLabUserAgentDetailBuilder builder() {
        return new GitLabUserAgentDetailBuilder();
    }

    public static GitLabUserAgentDetailBuilder builder(final GitLabUserAgentDetail from) {
        return new GitLabUserAgentDetailBuilder()
                .userAgent(from.userAgent())
                .ipAddress(from.ipAddress())
                .akismetSubmitted(from.akismetSubmitted());
    }

    public GitLabUserAgentDetailBuilder userAgent(final String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    public GitLabUserAgentDetailBuilder ipAddress(final String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }

    public GitLabUserAgentDetailBuilder akismetSubmitted(final Boolean akismetSubmitted) {
        this.akismetSubmitted = akismetSubmitted;
        return this;
    }

    public GitLabUserAgentDetail build() {
        return new GitLabUserAgentDetail(userAgent, ipAddress, akismetSubmitted);
    }
}
