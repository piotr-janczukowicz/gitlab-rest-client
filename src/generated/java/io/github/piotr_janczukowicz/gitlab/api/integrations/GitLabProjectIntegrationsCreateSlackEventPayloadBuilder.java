package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectIntegrationsCreateSlackEventPayloadBuilder {

    private String token;
    private String teamId;
    private String apiAppId;
    private Map<String, Object> event;
    private String type;
    private String eventId;
    private Instant eventTime;
    private List<String> authedUsers;

    private GitLabProjectIntegrationsCreateSlackEventPayloadBuilder() {}

    public static GitLabProjectIntegrationsCreateSlackEventPayloadBuilder builder() {
        return new GitLabProjectIntegrationsCreateSlackEventPayloadBuilder();
    }

    public static GitLabProjectIntegrationsCreateSlackEventPayloadBuilder builder(final GitLabProjectIntegrationsCreateSlackEventPayload from) {
        return new GitLabProjectIntegrationsCreateSlackEventPayloadBuilder()
                .token(from.token())
                .teamId(from.teamId())
                .apiAppId(from.apiAppId())
                .event(from.event())
                .type(from.type())
                .eventId(from.eventId())
                .eventTime(from.eventTime())
                .authedUsers(from.authedUsers());
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder teamId(final String teamId) {
        this.teamId = teamId;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder apiAppId(final String apiAppId) {
        this.apiAppId = apiAppId;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder event(final Map<String, Object> event) {
        this.event = event;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder eventId(final String eventId) {
        this.eventId = eventId;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder eventTime(final Instant eventTime) {
        this.eventTime = eventTime;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayloadBuilder authedUsers(final List<String> authedUsers) {
        this.authedUsers = authedUsers;
        return this;
    }

    public GitLabProjectIntegrationsCreateSlackEventPayload build() {
        return new GitLabProjectIntegrationsCreateSlackEventPayload(token, teamId, apiAppId, event, type, eventId, eventTime, authedUsers);
    }
}
