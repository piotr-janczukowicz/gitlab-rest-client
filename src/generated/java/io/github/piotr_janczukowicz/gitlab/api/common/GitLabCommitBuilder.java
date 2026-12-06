package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCommitBuilder {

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

    private GitLabCommitBuilder() {}

    public static GitLabCommitBuilder builder() {
        return new GitLabCommitBuilder();
    }

    public static GitLabCommitBuilder builder(final GitLabCommit from) {
        return new GitLabCommitBuilder()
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
                .webUrl(from.webUrl());
    }

    public GitLabCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCommitBuilder shortId(final String shortId) {
        this.shortId = shortId;
        return this;
    }

    public GitLabCommitBuilder createdAt(final OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCommitBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabCommitBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabCommitBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabCommitBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabCommitBuilder authoredDate(final OffsetDateTime authoredDate) {
        this.authoredDate = authoredDate;
        return this;
    }

    public GitLabCommitBuilder committerName(final String committerName) {
        this.committerName = committerName;
        return this;
    }

    public GitLabCommitBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitLabCommitBuilder committedDate(final OffsetDateTime committedDate) {
        this.committedDate = committedDate;
        return this;
    }

    public GitLabCommitBuilder trailers(final Map<String, Object> trailers) {
        this.trailers = trailers;
        return this;
    }

    public GitLabCommitBuilder extendedTrailers(final Map<String, Object> extendedTrailers) {
        this.extendedTrailers = extendedTrailers;
        return this;
    }

    public GitLabCommitBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCommit build() {
        return new GitLabCommit(id, shortId, createdAt, parentIds, title, message, authorName, authorEmail, authoredDate, committerName, committerEmail, committedDate, trailers, extendedTrailers, webUrl);
    }
}
