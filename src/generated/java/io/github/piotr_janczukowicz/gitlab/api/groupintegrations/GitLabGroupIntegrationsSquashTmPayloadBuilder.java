package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsSquashTmPayloadBuilder {

    private String url;
    private String token;
    private Boolean issuesEvents;
    private Boolean confidentialIssuesEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsSquashTmPayloadBuilder() {}

    public static GitLabGroupIntegrationsSquashTmPayloadBuilder builder() {
        return new GitLabGroupIntegrationsSquashTmPayloadBuilder();
    }

    public static GitLabGroupIntegrationsSquashTmPayloadBuilder builder(final GitLabGroupIntegrationsSquashTmPayload from) {
        return new GitLabGroupIntegrationsSquashTmPayloadBuilder()
                .url(from.url())
                .token(from.token())
                .issuesEvents(from.issuesEvents())
                .confidentialIssuesEvents(from.confidentialIssuesEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsSquashTmPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupIntegrationsSquashTmPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsSquashTmPayloadBuilder issuesEvents(final Boolean issuesEvents) {
        this.issuesEvents = issuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsSquashTmPayloadBuilder confidentialIssuesEvents(final Boolean confidentialIssuesEvents) {
        this.confidentialIssuesEvents = confidentialIssuesEvents;
        return this;
    }

    public GitLabGroupIntegrationsSquashTmPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsSquashTmPayload build() {
        return new GitLabGroupIntegrationsSquashTmPayload(url, token, issuesEvents, confidentialIssuesEvents, useInheritedSettings);
    }
}
