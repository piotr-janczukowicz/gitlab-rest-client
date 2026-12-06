package io.github.piotr_janczukowicz.gitlab.api.resourceiterationevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIteration;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabResourceIterationEventBuilder {

    private Long id;
    private GitLabUserBasic user;
    private Instant createdAt;
    private String resourceType;
    private Long resourceId;
    private GitLabIteration iteration;
    private String action;

    private GitLabResourceIterationEventBuilder() {}

    public static GitLabResourceIterationEventBuilder builder() {
        return new GitLabResourceIterationEventBuilder();
    }

    public static GitLabResourceIterationEventBuilder builder(final GitLabResourceIterationEvent from) {
        return new GitLabResourceIterationEventBuilder()
                .id(from.id())
                .user(from.user())
                .createdAt(from.createdAt())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId())
                .iteration(from.iteration())
                .action(from.action());
    }

    public GitLabResourceIterationEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceIterationEventBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabResourceIterationEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceIterationEventBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceIterationEventBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceIterationEventBuilder iteration(final GitLabIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabResourceIterationEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabResourceIterationEvent build() {
        return new GitLabResourceIterationEvent(id, user, createdAt, resourceType, resourceId, iteration, action);
    }
}
