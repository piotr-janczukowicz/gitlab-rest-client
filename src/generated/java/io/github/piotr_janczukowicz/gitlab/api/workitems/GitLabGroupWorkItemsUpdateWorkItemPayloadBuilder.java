package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder {

    private String title;
    private Boolean confidential;
    private GitLabGroupWorkItemsUpdateWorkItemStateEvent stateEvent;
    private Integer lockVersion;
    private String workItemTypeName;
    private Long workItemTypeId;
    private GitLabGroupWorkItemsUpdateWorkItemFeatures features;
    private String fields;

    private GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemPayload from) {
        return new GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder()
                .title(from.title())
                .confidential(from.confidential())
                .stateEvent(from.stateEvent())
                .lockVersion(from.lockVersion())
                .workItemTypeName(from.workItemTypeName())
                .workItemTypeId(from.workItemTypeId())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder stateEvent(final GitLabGroupWorkItemsUpdateWorkItemStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder workItemTypeName(final String workItemTypeName) {
        this.workItemTypeName = workItemTypeName;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder workItemTypeId(final Long workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder features(final GitLabGroupWorkItemsUpdateWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemPayload build() {
        return new GitLabGroupWorkItemsUpdateWorkItemPayload(title, confidential, stateEvent, lockVersion, workItemTypeName, workItemTypeId, features, fields);
    }
}
