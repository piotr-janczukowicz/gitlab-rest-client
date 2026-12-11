package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder {

    private String title;
    private Boolean confidential;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent stateEvent;
    private Integer lockVersion;
    private String workItemTypeName;
    private Long workItemTypeId;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures features;
    private String fields;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder()
                .title(from.title())
                .confidential(from.confidential())
                .stateEvent(from.stateEvent())
                .lockVersion(from.lockVersion())
                .workItemTypeName(from.workItemTypeName())
                .workItemTypeId(from.workItemTypeId())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder stateEvent(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder workItemTypeName(final String workItemTypeName) {
        this.workItemTypeName = workItemTypeName;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder workItemTypeId(final Long workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder features(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload(title, confidential, stateEvent, lockVersion, workItemTypeName, workItemTypeId, features, fields);
    }
}
