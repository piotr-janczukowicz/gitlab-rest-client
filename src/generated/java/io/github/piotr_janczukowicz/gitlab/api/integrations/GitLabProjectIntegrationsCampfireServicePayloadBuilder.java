package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsCampfireServicePayloadBuilder {

    private String token;
    private String subdomain;
    private String room;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsCampfireServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsCampfireServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsCampfireServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsCampfireServicePayloadBuilder builder(final GitLabProjectIntegrationsCampfireServicePayload from) {
        return new GitLabProjectIntegrationsCampfireServicePayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .room(from.room())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsCampfireServicePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsCampfireServicePayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabProjectIntegrationsCampfireServicePayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabProjectIntegrationsCampfireServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsCampfireServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsCampfireServicePayload build() {
        return new GitLabProjectIntegrationsCampfireServicePayload(token, subdomain, room, pushEvents, useInheritedSettings);
    }
}
