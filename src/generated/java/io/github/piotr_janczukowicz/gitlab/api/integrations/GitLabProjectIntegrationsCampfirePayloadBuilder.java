package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsCampfirePayloadBuilder {

    private String token;
    private String subdomain;
    private String room;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsCampfirePayloadBuilder() {}

    public static GitLabProjectIntegrationsCampfirePayloadBuilder builder() {
        return new GitLabProjectIntegrationsCampfirePayloadBuilder();
    }

    public static GitLabProjectIntegrationsCampfirePayloadBuilder builder(final GitLabProjectIntegrationsCampfirePayload from) {
        return new GitLabProjectIntegrationsCampfirePayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .room(from.room())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsCampfirePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsCampfirePayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabProjectIntegrationsCampfirePayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabProjectIntegrationsCampfirePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsCampfirePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsCampfirePayload build() {
        return new GitLabProjectIntegrationsCampfirePayload(token, subdomain, room, pushEvents, useInheritedSettings);
    }
}
