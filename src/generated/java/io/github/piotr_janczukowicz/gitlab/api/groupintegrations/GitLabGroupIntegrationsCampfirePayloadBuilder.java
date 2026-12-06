package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsCampfirePayloadBuilder {

    private String token;
    private String subdomain;
    private String room;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsCampfirePayloadBuilder() {}

    public static GitLabGroupIntegrationsCampfirePayloadBuilder builder() {
        return new GitLabGroupIntegrationsCampfirePayloadBuilder();
    }

    public static GitLabGroupIntegrationsCampfirePayloadBuilder builder(final GitLabGroupIntegrationsCampfirePayload from) {
        return new GitLabGroupIntegrationsCampfirePayloadBuilder()
                .token(from.token())
                .subdomain(from.subdomain())
                .room(from.room())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsCampfirePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupIntegrationsCampfirePayloadBuilder subdomain(final String subdomain) {
        this.subdomain = subdomain;
        return this;
    }

    public GitLabGroupIntegrationsCampfirePayloadBuilder room(final String room) {
        this.room = room;
        return this;
    }

    public GitLabGroupIntegrationsCampfirePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsCampfirePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsCampfirePayload build() {
        return new GitLabGroupIntegrationsCampfirePayload(token, subdomain, room, pushEvents, useInheritedSettings);
    }
}
