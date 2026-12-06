package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabMilestoneWithStatsBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String groupId;
    private String title;
    private String description;
    private GitLabMilestoneState state;
    private Instant createdAt;
    private Instant updatedAt;
    private LocalDate dueDate;
    private LocalDate startDate;
    private Boolean expired;
    private String webUrl;
    private GitLabMilestoneWithStatsIssueStats issueStats;

    private GitLabMilestoneWithStatsBuilder() {}

    public static GitLabMilestoneWithStatsBuilder builder() {
        return new GitLabMilestoneWithStatsBuilder();
    }

    public static GitLabMilestoneWithStatsBuilder builder(final GitLabMilestoneWithStats from) {
        return new GitLabMilestoneWithStatsBuilder()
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
                .webUrl(from.webUrl())
                .issueStats(from.issueStats());
    }

    public GitLabMilestoneWithStatsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder state(final GitLabMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder expired(final Boolean expired) {
        this.expired = expired;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabMilestoneWithStatsBuilder issueStats(final GitLabMilestoneWithStatsIssueStats issueStats) {
        this.issueStats = issueStats;
        return this;
    }

    public GitLabMilestoneWithStats build() {
        return new GitLabMilestoneWithStats(id, iid, projectId, groupId, title, description, state, createdAt, updatedAt, dueDate, startDate, expired, webUrl, issueStats);
    }
}
