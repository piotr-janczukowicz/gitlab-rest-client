package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPushEventPayloadBuilder {

    private Integer commitCount;
    private String action;
    private String refType;
    private String commitFrom;
    private String commitTo;
    private String ref;
    private String commitTitle;
    private Integer refCount;

    private GitLabPushEventPayloadBuilder() {}

    public static GitLabPushEventPayloadBuilder builder() {
        return new GitLabPushEventPayloadBuilder();
    }

    public static GitLabPushEventPayloadBuilder builder(final GitLabPushEventPayload from) {
        return new GitLabPushEventPayloadBuilder()
                .commitCount(from.commitCount())
                .action(from.action())
                .refType(from.refType())
                .commitFrom(from.commitFrom())
                .commitTo(from.commitTo())
                .ref(from.ref())
                .commitTitle(from.commitTitle())
                .refCount(from.refCount());
    }

    public GitLabPushEventPayloadBuilder commitCount(final Integer commitCount) {
        this.commitCount = commitCount;
        return this;
    }

    public GitLabPushEventPayloadBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabPushEventPayloadBuilder refType(final String refType) {
        this.refType = refType;
        return this;
    }

    public GitLabPushEventPayloadBuilder commitFrom(final String commitFrom) {
        this.commitFrom = commitFrom;
        return this;
    }

    public GitLabPushEventPayloadBuilder commitTo(final String commitTo) {
        this.commitTo = commitTo;
        return this;
    }

    public GitLabPushEventPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabPushEventPayloadBuilder commitTitle(final String commitTitle) {
        this.commitTitle = commitTitle;
        return this;
    }

    public GitLabPushEventPayloadBuilder refCount(final Integer refCount) {
        this.refCount = refCount;
        return this;
    }

    public GitLabPushEventPayload build() {
        return new GitLabPushEventPayload(commitCount, action, refType, commitFrom, commitTo, ref, commitTitle, refCount);
    }
}
