package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabIterationBuilder {

    private Long id;
    private Long iid;
    private Integer sequence;
    private Long groupId;
    private String title;
    private String description;
    private GitLabIterationState state;
    private Instant createdAt;
    private Instant updatedAt;
    private LocalDate startDate;
    private LocalDate dueDate;
    private String webUrl;

    private GitLabIterationBuilder() {}

    public static GitLabIterationBuilder builder() {
        return new GitLabIterationBuilder();
    }

    public static GitLabIterationBuilder builder(final GitLabIteration from) {
        return new GitLabIterationBuilder()
                .id(from.id())
                .iid(from.iid())
                .sequence(from.sequence())
                .groupId(from.groupId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .startDate(from.startDate())
                .dueDate(from.dueDate())
                .webUrl(from.webUrl());
    }

    public GitLabIterationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIterationBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIterationBuilder sequence(final Integer sequence) {
        this.sequence = sequence;
        return this;
    }

    public GitLabIterationBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabIterationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIterationBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIterationBuilder state(final GitLabIterationState state) {
        this.state = state;
        return this;
    }

    public GitLabIterationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIterationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabIterationBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIterationBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabIterationBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabIteration build() {
        return new GitLabIteration(id, iid, sequence, groupId, title, description, state, createdAt, updatedAt, startDate, dueDate, webUrl);
    }
}
