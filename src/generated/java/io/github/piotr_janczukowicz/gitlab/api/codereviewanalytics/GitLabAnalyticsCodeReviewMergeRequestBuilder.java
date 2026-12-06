package io.github.piotr_janczukowicz.gitlab.api.codereviewanalytics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabAnalyticsCodeReviewMergeRequestBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;
    private String webUrl;
    private GitLabMilestone milestone;
    private GitLabUserBasic author;
    private List<GitLabUserBasic> approvedBy;
    private Integer notesCount;
    private Integer reviewTime;
    private Map<String, Object> diffStats;

    private GitLabAnalyticsCodeReviewMergeRequestBuilder() {}

    public static GitLabAnalyticsCodeReviewMergeRequestBuilder builder() {
        return new GitLabAnalyticsCodeReviewMergeRequestBuilder();
    }

    public static GitLabAnalyticsCodeReviewMergeRequestBuilder builder(final GitLabAnalyticsCodeReviewMergeRequest from) {
        return new GitLabAnalyticsCodeReviewMergeRequestBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .webUrl(from.webUrl())
                .milestone(from.milestone())
                .author(from.author())
                .approvedBy(from.approvedBy())
                .notesCount(from.notesCount())
                .reviewTime(from.reviewTime())
                .diffStats(from.diffStats());
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder approvedBy(final List<GitLabUserBasic> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder notesCount(final Integer notesCount) {
        this.notesCount = notesCount;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder reviewTime(final Integer reviewTime) {
        this.reviewTime = reviewTime;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequestBuilder diffStats(final Map<String, Object> diffStats) {
        this.diffStats = diffStats;
        return this;
    }

    public GitLabAnalyticsCodeReviewMergeRequest build() {
        return new GitLabAnalyticsCodeReviewMergeRequest(id, iid, projectId, title, description, state, createdAt, updatedAt, webUrl, milestone, author, approvedBy, notesCount, reviewTime, diffStats);
    }
}
