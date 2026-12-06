package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCommitDetailBuilder {

    private String id;
    private String shortId;
    private OffsetDateTime createdAt;
    private List<String> parentIds;
    private String title;
    private String message;
    private String authorName;
    private String authorEmail;
    private OffsetDateTime authoredDate;
    private String committerName;
    private String committerEmail;
    private OffsetDateTime committedDate;
    private Map<String, Object> trailers;
    private Map<String, Object> extendedTrailers;
    private String webUrl;
    private GitLabCommitStats stats;
    private String status;
    private Long projectId;
    private GitLabCiPipelineBasic lastPipeline;

    private GitLabCommitDetailBuilder() {}

    public static GitLabCommitDetailBuilder builder() {
        return new GitLabCommitDetailBuilder();
    }

    public static GitLabCommitDetailBuilder builder(final GitLabCommitDetail from) {
        return new GitLabCommitDetailBuilder()
                .id(from.id())
                .shortId(from.shortId())
                .createdAt(from.createdAt())
                .parentIds(from.parentIds())
                .title(from.title())
                .message(from.message())
                .authorName(from.authorName())
                .authorEmail(from.authorEmail())
                .authoredDate(from.authoredDate())
                .committerName(from.committerName())
                .committerEmail(from.committerEmail())
                .committedDate(from.committedDate())
                .trailers(from.trailers())
                .extendedTrailers(from.extendedTrailers())
                .webUrl(from.webUrl())
                .stats(from.stats())
                .status(from.status())
                .projectId(from.projectId())
                .lastPipeline(from.lastPipeline());
    }

    public GitLabCommitDetailBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCommitDetailBuilder shortId(final String shortId) {
        this.shortId = shortId;
        return this;
    }

    public GitLabCommitDetailBuilder createdAt(final OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCommitDetailBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabCommitDetailBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCommitDetailBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabCommitDetailBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabCommitDetailBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabCommitDetailBuilder authoredDate(final OffsetDateTime authoredDate) {
        this.authoredDate = authoredDate;
        return this;
    }

    public GitLabCommitDetailBuilder committerName(final String committerName) {
        this.committerName = committerName;
        return this;
    }

    public GitLabCommitDetailBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitLabCommitDetailBuilder committedDate(final OffsetDateTime committedDate) {
        this.committedDate = committedDate;
        return this;
    }

    public GitLabCommitDetailBuilder trailers(final Map<String, Object> trailers) {
        this.trailers = trailers;
        return this;
    }

    public GitLabCommitDetailBuilder extendedTrailers(final Map<String, Object> extendedTrailers) {
        this.extendedTrailers = extendedTrailers;
        return this;
    }

    public GitLabCommitDetailBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCommitDetailBuilder stats(final GitLabCommitStats stats) {
        this.stats = stats;
        return this;
    }

    public GitLabCommitDetailBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabCommitDetailBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCommitDetailBuilder lastPipeline(final GitLabCiPipelineBasic lastPipeline) {
        this.lastPipeline = lastPipeline;
        return this;
    }

    public GitLabCommitDetail build() {
        return new GitLabCommitDetail(id, shortId, createdAt, parentIds, title, message, authorName, authorEmail, authoredDate, committerName, committerEmail, committedDate, trailers, extendedTrailers, webUrl, stats, status, projectId, lastPipeline);
    }
}
