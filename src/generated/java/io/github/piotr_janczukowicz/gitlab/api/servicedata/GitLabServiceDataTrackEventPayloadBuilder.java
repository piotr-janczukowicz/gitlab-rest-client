package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabServiceDataTrackEventPayloadBuilder {

    private String event;
    private Long namespaceId;
    private Long projectId;
    private String projectPath;
    private Map<String, Object> additionalProperties;
    private Boolean sendToSnowplow;

    private GitLabServiceDataTrackEventPayloadBuilder() {}

    public static GitLabServiceDataTrackEventPayloadBuilder builder() {
        return new GitLabServiceDataTrackEventPayloadBuilder();
    }

    public static GitLabServiceDataTrackEventPayloadBuilder builder(final GitLabServiceDataTrackEventPayload from) {
        return new GitLabServiceDataTrackEventPayloadBuilder()
                .event(from.event())
                .namespaceId(from.namespaceId())
                .projectId(from.projectId())
                .projectPath(from.projectPath())
                .additionalProperties(from.additionalProperties())
                .sendToSnowplow(from.sendToSnowplow());
    }

    public GitLabServiceDataTrackEventPayloadBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitLabServiceDataTrackEventPayloadBuilder namespaceId(final Long namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabServiceDataTrackEventPayloadBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabServiceDataTrackEventPayloadBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabServiceDataTrackEventPayloadBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitLabServiceDataTrackEventPayloadBuilder sendToSnowplow(final Boolean sendToSnowplow) {
        this.sendToSnowplow = sendToSnowplow;
        return this;
    }

    public GitLabServiceDataTrackEventPayload build() {
        return new GitLabServiceDataTrackEventPayload(event, namespaceId, projectId, projectPath, additionalProperties, sendToSnowplow);
    }
}
