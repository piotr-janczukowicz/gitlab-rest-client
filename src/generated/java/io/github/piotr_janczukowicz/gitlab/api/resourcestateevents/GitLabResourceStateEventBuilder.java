package io.github.piotr_janczukowicz.gitlab.api.resourcestateevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabResourceStateEventBuilder {

    private Long id;
    private GitLabUserBasic user;
    private Instant createdAt;
    private String resourceType;
    private Long resourceId;
    private String sourceCommit;
    private Long sourceMergeRequestId;
    private String state;

    private GitLabResourceStateEventBuilder() {}

    public static GitLabResourceStateEventBuilder builder() {
        return new GitLabResourceStateEventBuilder();
    }

    public static GitLabResourceStateEventBuilder builder(final GitLabResourceStateEvent from) {
        return new GitLabResourceStateEventBuilder()
                .id(from.id())
                .user(from.user())
                .createdAt(from.createdAt())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId())
                .sourceCommit(from.sourceCommit())
                .sourceMergeRequestId(from.sourceMergeRequestId())
                .state(from.state());
    }

    public GitLabResourceStateEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceStateEventBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabResourceStateEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceStateEventBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceStateEventBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceStateEventBuilder sourceCommit(final String sourceCommit) {
        this.sourceCommit = sourceCommit;
        return this;
    }

    public GitLabResourceStateEventBuilder sourceMergeRequestId(final Long sourceMergeRequestId) {
        this.sourceMergeRequestId = sourceMergeRequestId;
        return this;
    }

    public GitLabResourceStateEventBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabResourceStateEvent build() {
        return new GitLabResourceStateEvent(id, user, createdAt, resourceType, resourceId, sourceCommit, sourceMergeRequestId, state);
    }
}
