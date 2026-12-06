package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabMilestoneBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private Long groupId;
    private String title;
    private String description;
    private GitLabMilestoneState state;
    private Instant createdAt;
    private Instant updatedAt;
    private LocalDate dueDate;
    private LocalDate startDate;
    private Boolean expired;
    private String webUrl;

    private GitLabMilestoneBuilder() {}

    public static GitLabMilestoneBuilder builder() {
        return new GitLabMilestoneBuilder();
    }

    public static GitLabMilestoneBuilder builder(final GitLabMilestone from) {
        return new GitLabMilestoneBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .dueDate(from.dueDate())
                .startDate(from.startDate())
                .expired(from.expired())
                .webUrl(from.webUrl());
    }

    public GitLabMilestoneBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMilestoneBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMilestoneBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMilestoneBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMilestoneBuilder state(final GitLabMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitLabMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMilestoneBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabMilestoneBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMilestoneBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabMilestoneBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMilestone build() {
        return new GitLabMilestone(id, iid, projectId, groupId, title, description, state, createdAt, updatedAt, dueDate, startDate, expired, webUrl);
    }
}
