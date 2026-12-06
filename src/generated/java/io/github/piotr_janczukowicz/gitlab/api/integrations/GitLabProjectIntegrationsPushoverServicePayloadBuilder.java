package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsPushoverServicePayloadBuilder {

    private String apiKey;
    private String userKey;
    private String device;
    private String priority;
    private String sound;
    private Boolean pushEvents;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsPushoverServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsPushoverServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsPushoverServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsPushoverServicePayloadBuilder builder(final GitLabProjectIntegrationsPushoverServicePayload from) {
        return new GitLabProjectIntegrationsPushoverServicePayloadBuilder()
                .apiKey(from.apiKey())
                .userKey(from.userKey())
                .device(from.device())
                .priority(from.priority())
                .sound(from.sound())
                .pushEvents(from.pushEvents())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder apiKey(final String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder userKey(final String userKey) {
        this.userKey = userKey;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder device(final String device) {
        this.device = device;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder priority(final String priority) {
        this.priority = priority;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder sound(final String sound) {
        this.sound = sound;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder pushEvents(final Boolean pushEvents) {
        this.pushEvents = pushEvents;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsPushoverServicePayload build() {
        return new GitLabProjectIntegrationsPushoverServicePayload(apiKey, userKey, device, priority, sound, pushEvents, useInheritedSettings);
    }
}
