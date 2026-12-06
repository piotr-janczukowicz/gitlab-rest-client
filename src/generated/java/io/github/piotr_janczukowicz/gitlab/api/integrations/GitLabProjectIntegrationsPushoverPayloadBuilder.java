package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPushoverPayloadBuilder {

    private String apiKey;
    private String userKey;
    private String device;
    private String priority;
    private String sound;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPushoverPayloadBuilder() {}

    public static GitLabProjectIntegrationsPushoverPayloadBuilder builder() {
        return new GitLabProjectIntegrationsPushoverPayloadBuilder();
    }

    public static GitLabProjectIntegrationsPushoverPayloadBuilder builder(final GitLabProjectIntegrationsPushoverPayload from) {
        return new GitLabProjectIntegrationsPushoverPayloadBuilder()
                .apiKey(from.apiKey())
                .userKey(from.userKey())
                .device(from.device())
                .priority(from.priority())
                .sound(from.sound())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder userKey(final String userKey) {
        this.userKey = userKey;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder device(final String device) {
        this.device = device;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder priority(final String priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder sound(final String sound) {
        this.sound = sound;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPushoverPayload build() {
        return new GitLabProjectIntegrationsPushoverPayload(apiKey, userKey, device, priority, sound, pushEvents, useInheritedSettings);
    }
}
