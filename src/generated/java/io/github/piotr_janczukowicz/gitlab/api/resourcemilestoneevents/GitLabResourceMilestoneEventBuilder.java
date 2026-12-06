package io.github.piotr_janczukowicz.gitlab.api.resourcemilestoneevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabResourceMilestoneEventBuilder {

    private Long id;
    private GitLabUserBasic user;
    private Instant createdAt;
    private String resourceType;
    private Long resourceId;
    private GitLabMilestone milestone;
    private String action;
    private String state;

    private GitLabResourceMilestoneEventBuilder() {}

    public static GitLabResourceMilestoneEventBuilder builder() {
        return new GitLabResourceMilestoneEventBuilder();
    }

    public static GitLabResourceMilestoneEventBuilder builder(final GitLabResourceMilestoneEvent from) {
        return new GitLabResourceMilestoneEventBuilder()
                .id(from.id())
                .user(from.user())
                .createdAt(from.createdAt())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId())
                .milestone(from.milestone())
                .action(from.action())
                .state(from.state());
    }

    public GitLabResourceMilestoneEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabResourceMilestoneEventBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabResourceMilestoneEvent build() {
        return new GitLabResourceMilestoneEvent(id, user, createdAt, resourceType, resourceId, milestone, action, state);
    }
}
