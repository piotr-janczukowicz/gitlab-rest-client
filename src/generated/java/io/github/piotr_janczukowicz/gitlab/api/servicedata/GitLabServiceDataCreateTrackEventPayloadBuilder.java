package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabServiceDataCreateTrackEventPayloadBuilder {

    private List<Map<String, Object>> events;

    private GitLabServiceDataCreateTrackEventPayloadBuilder() {}

    public static GitLabServiceDataCreateTrackEventPayloadBuilder builder() {
        return new GitLabServiceDataCreateTrackEventPayloadBuilder();
    }

    public static GitLabServiceDataCreateTrackEventPayloadBuilder builder(final GitLabServiceDataCreateTrackEventPayload from) {
        return new GitLabServiceDataCreateTrackEventPayloadBuilder()
                .events(from.events());
    }

    public GitLabServiceDataCreateTrackEventPayloadBuilder events(final List<Map<String, Object>> events) {
        this.events = events;
        return this;
    }

    public GitLabServiceDataCreateTrackEventPayload build() {
        return new GitLabServiceDataCreateTrackEventPayload(events);
    }
}
