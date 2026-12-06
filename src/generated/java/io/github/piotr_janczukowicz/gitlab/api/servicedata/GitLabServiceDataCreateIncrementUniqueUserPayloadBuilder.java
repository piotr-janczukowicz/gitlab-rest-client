package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder {

    private String event;

    private GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder() {}

    public static GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder builder() {
        return new GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder();
    }

    public static GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder builder(final GitLabServiceDataCreateIncrementUniqueUserPayload from) {
        return new GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder()
                .event(from.event());
    }

    public GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitLabServiceDataCreateIncrementUniqueUserPayload build() {
        return new GitLabServiceDataCreateIncrementUniqueUserPayload(event);
    }
}
