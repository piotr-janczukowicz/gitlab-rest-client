package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemPayloadBuilder {

    private String title;
    private GitLabGroupWorkItemsCreateWorkItemTypeName workItemTypeName;
    private Long workItemTypeId;
    private Boolean confidential;
    private Instant createdAt;
    private GitLabGroupWorkItemsCreateWorkItemFeatures features;
    private String fields;

    private GitLabGroupWorkItemsCreateWorkItemPayloadBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemPayloadBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemPayloadBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemPayloadBuilder builder(final GitLabGroupWorkItemsCreateWorkItemPayload from) {
        return new GitLabGroupWorkItemsCreateWorkItemPayloadBuilder()
                .title(from.title())
                .workItemTypeName(from.workItemTypeName())
                .workItemTypeId(from.workItemTypeId())
                .confidential(from.confidential())
                .createdAt(from.createdAt())
                .features(from.features())
                .fields(from.fields());
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder workItemTypeName(final GitLabGroupWorkItemsCreateWorkItemTypeName workItemTypeName) {
        this.workItemTypeName = workItemTypeName;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder workItemTypeId(final Long workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder features(final GitLabGroupWorkItemsCreateWorkItemFeatures features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayloadBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemPayload build() {
        return new GitLabGroupWorkItemsCreateWorkItemPayload(title, workItemTypeName, workItemTypeId, confidential, createdAt, features, fields);
    }
}
