package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemPayloadBuilder {

    private String title;
    private GitLabProjectWorkItemsCreateWorkItemTypeName workItemTypeName;
    private Long workItemTypeId;
    private Boolean confidential;
    private Instant createdAt;
    private GitLabProjectWorkItemsCreateWorkItemFeatures features;
    private String fields;

    private GitLabProjectWorkItemsCreateWorkItemPayloadBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemPayloadBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemPayloadBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemPayloadBuilder builder(final GitLabProjectWorkItemsCreateWorkItemPayload from) {
        return new GitLabProjectWorkItemsCreateWorkItemPayloadBuilder()
                .title(from.title())
                .workItemTypeName(from.workItemTypeName())
                .workItemTypeId(from.workItemTypeId())
                .confidential(from.confidential())
                .createdAt(from.createdAt())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder workItemTypeName(final GitLabProjectWorkItemsCreateWorkItemTypeName workItemTypeName) {
        this.workItemTypeName = workItemTypeName;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder workItemTypeId(final Long workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder features(final GitLabProjectWorkItemsCreateWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemPayload build() {
        return new GitLabProjectWorkItemsCreateWorkItemPayload(title, workItemTypeName, workItemTypeId, confidential, createdAt, features, fields);
    }
}
