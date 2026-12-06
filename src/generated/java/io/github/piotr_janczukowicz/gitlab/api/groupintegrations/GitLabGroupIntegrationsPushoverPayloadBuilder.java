package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsPushoverPayloadBuilder {

    private String apiKey;
    private String userKey;
    private String device;
    private String priority;
    private String sound;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsPushoverPayloadBuilder() {}

    public static GitLabGroupIntegrationsPushoverPayloadBuilder builder() {
        return new GitLabGroupIntegrationsPushoverPayloadBuilder();
    }

    public static GitLabGroupIntegrationsPushoverPayloadBuilder builder(final GitLabGroupIntegrationsPushoverPayload from) {
        return new GitLabGroupIntegrationsPushoverPayloadBuilder()
                .apiKey(from.apiKey())
                .userKey(from.userKey())
                .device(from.device())
                .priority(from.priority())
                .sound(from.sound())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder userKey(final String userKey) {
        this.userKey = userKey;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder device(final String device) {
        this.device = device;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder priority(final String priority) {
        this.priority = priority;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder sound(final String sound) {
        this.sound = sound;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsPushoverPayload build() {
        return new GitLabGroupIntegrationsPushoverPayload(apiKey, userKey, device, priority, sound, pushEvents, useInheritedSettings);
    }
}
