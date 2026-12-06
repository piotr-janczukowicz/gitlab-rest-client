package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabServiceDataIncrementCounterPayloadBuilder {

    private String event;

    private GitLabServiceDataIncrementCounterPayloadBuilder() {}

    public static GitLabServiceDataIncrementCounterPayloadBuilder builder() {
        return new GitLabServiceDataIncrementCounterPayloadBuilder();
    }

    public static GitLabServiceDataIncrementCounterPayloadBuilder builder(final GitLabServiceDataIncrementCounterPayload from) {
        return new GitLabServiceDataIncrementCounterPayloadBuilder()
                .event(from.event());
    }

    public GitLabServiceDataIncrementCounterPayloadBuilder event(final String event) {
        this.event = event;
        return this;
    }

    public GitLabServiceDataIncrementCounterPayload build() {
        return new GitLabServiceDataIncrementCounterPayload(event);
    }
}
