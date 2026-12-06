package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsSquashTmPayloadBuilder {

    private String url;
    private String token;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsSquashTmPayloadBuilder() {}

    public static GitLabProjectIntegrationsSquashTmPayloadBuilder builder() {
        return new GitLabProjectIntegrationsSquashTmPayloadBuilder();
    }

    public static GitLabProjectIntegrationsSquashTmPayloadBuilder builder(final GitLabProjectIntegrationsSquashTmPayload from) {
        return new GitLabProjectIntegrationsSquashTmPayloadBuilder()
                .url(from.url())
                .token(from.token())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsSquashTmPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsSquashTmPayload build() {
        return new GitLabProjectIntegrationsSquashTmPayload(url, token, issuesEvents, confidentialIssuesEvents, useInheritedSettings);
    }
}
