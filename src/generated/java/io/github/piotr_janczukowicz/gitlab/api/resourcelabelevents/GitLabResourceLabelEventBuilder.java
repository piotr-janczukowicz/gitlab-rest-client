package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLabelBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabResourceLabelEventBuilder {

    private Long id;
    private GitLabUserBasic user;
    private Instant createdAt;
    private String resourceType;
    private Long resourceId;
    private GitLabLabelBasic label;
    private String action;

    private GitLabResourceLabelEventBuilder() {}

    public static GitLabResourceLabelEventBuilder builder() {
        return new GitLabResourceLabelEventBuilder();
    }

    public static GitLabResourceLabelEventBuilder builder(final GitLabResourceLabelEvent from) {
        return new GitLabResourceLabelEventBuilder()
                .id(from.id())
                .user(from.user())
                .createdAt(from.createdAt())
                .resourceType(from.resourceType())
                .resourceId(from.resourceId())
                .label(from.label())
                .action(from.action());
    }

    public GitLabResourceLabelEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceLabelEventBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabResourceLabelEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceLabelEventBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitLabResourceLabelEventBuilder resourceId(final Long resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabResourceLabelEventBuilder label(final GitLabLabelBasic label) {
        this.label = label;
        return this;
    }

    public GitLabResourceLabelEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabResourceLabelEvent build() {
        return new GitLabResourceLabelEvent(id, user, createdAt, resourceType, resourceId, label, action);
    }
}
