package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder {

    private String title;
    private Boolean confidential;
    private GitLabProjectWorkItemsUpdateWorkItemStateEvent stateEvent;
    private Integer lockVersion;
    private GitLabProjectWorkItemsUpdateWorkItemFeatures features;
    private String fields;

    private GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemPayload from) {
        return new GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder()
                .title(from.title())
                .confidential(from.confidential())
                .stateEvent(from.stateEvent())
                .lockVersion(from.lockVersion())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder stateEvent(final GitLabProjectWorkItemsUpdateWorkItemStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder features(final GitLabProjectWorkItemsUpdateWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemPayload build() {
        return new GitLabProjectWorkItemsUpdateWorkItemPayload(title, confidential, stateEvent, lockVersion, features, fields);
    }
}
