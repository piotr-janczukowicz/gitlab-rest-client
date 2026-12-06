package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsSquashTmServicePayloadBuilder {

    private String url;
    private String token;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsSquashTmServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsSquashTmServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsSquashTmServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsSquashTmServicePayloadBuilder builder(final GitLabProjectIntegrationsSquashTmServicePayload from) {
        return new GitLabProjectIntegrationsSquashTmServicePayloadBuilder()
                .url(from.url())
                .token(from.token())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsSquashTmServicePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmServicePayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmServicePayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmServicePayload build() {
        return new GitLabProjectIntegrationsSquashTmServicePayload(url, token, issuesEvents, confidentialIssuesEvents, useInheritedSettings);
    }
}
