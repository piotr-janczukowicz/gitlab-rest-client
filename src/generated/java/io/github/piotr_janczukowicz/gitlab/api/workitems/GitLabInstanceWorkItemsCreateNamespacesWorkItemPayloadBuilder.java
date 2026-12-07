package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder {

    private String title;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName workItemTypeName;
    private Long workItemTypeId;
    private Boolean confidential;
    private Instant createdAt;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures features;
    private String fields;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder()
                .title(from.title())
                .workItemTypeName(from.workItemTypeName())
                .workItemTypeId(from.workItemTypeId())
                .confidential(from.confidential())
                .createdAt(from.createdAt())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder workItemTypeName(final GitLabInstanceWorkItemsCreateNamespacesWorkItemTypeName workItemTypeName) {
        this.workItemTypeName = workItemTypeName;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder workItemTypeId(final Long workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder features(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload(title, workItemTypeName, workItemTypeId, confidential, createdAt, features, fields);
    }
}
