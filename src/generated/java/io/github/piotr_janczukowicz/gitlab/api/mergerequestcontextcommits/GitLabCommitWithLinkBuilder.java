package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCommitWithLinkBuilder {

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
    private GitLabUserPath author;
    private String authorGravatarUrl;
    private String commitUrl;
    private String commitPath;
    private String descriptionHtml;
    private String titleHtml;
    private String signatureHtml;
    private String prevCommitId;
    private String nextCommitId;
    private String pipelineStatusPath;

    private GitLabCommitWithLinkBuilder() {}

    public static GitLabCommitWithLinkBuilder builder() {
        return new GitLabCommitWithLinkBuilder();
    }

    public static GitLabCommitWithLinkBuilder builder(final GitLabCommitWithLink from) {
        return new GitLabCommitWithLinkBuilder()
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
                .author(from.author())
                .authorGravatarUrl(from.authorGravatarUrl())
                .commitUrl(from.commitUrl())
                .commitPath(from.commitPath())
                .descriptionHtml(from.descriptionHtml())
                .titleHtml(from.titleHtml())
                .signatureHtml(from.signatureHtml())
                .prevCommitId(from.prevCommitId())
                .nextCommitId(from.nextCommitId())
                .pipelineStatusPath(from.pipelineStatusPath());
    }

    public GitLabCommitWithLinkBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCommitWithLinkBuilder shortId(final String shortId) {
        this.shortId = shortId;
        return this;
    }

    public GitLabCommitWithLinkBuilder createdAt(final OffsetDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCommitWithLinkBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabCommitWithLinkBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCommitWithLinkBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabCommitWithLinkBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabCommitWithLinkBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabCommitWithLinkBuilder authoredDate(final OffsetDateTime authoredDate) {
        this.authoredDate = authoredDate;
        return this;
    }

    public GitLabCommitWithLinkBuilder committerName(final String committerName) {
        this.committerName = committerName;
        return this;
    }

    public GitLabCommitWithLinkBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitLabCommitWithLinkBuilder committedDate(final OffsetDateTime committedDate) {
        this.committedDate = committedDate;
        return this;
    }

    public GitLabCommitWithLinkBuilder trailers(final Map<String, Object> trailers) {
        this.trailers = trailers;
        return this;
    }

    public GitLabCommitWithLinkBuilder extendedTrailers(final Map<String, Object> extendedTrailers) {
        this.extendedTrailers = extendedTrailers;
        return this;
    }

    public GitLabCommitWithLinkBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCommitWithLinkBuilder author(final GitLabUserPath author) {
        this.author = author;
        return this;
    }

    public GitLabCommitWithLinkBuilder authorGravatarUrl(final String authorGravatarUrl) {
        this.authorGravatarUrl = authorGravatarUrl;
        return this;
    }

    public GitLabCommitWithLinkBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitLabCommitWithLinkBuilder commitPath(final String commitPath) {
        this.commitPath = commitPath;
        return this;
    }

    public GitLabCommitWithLinkBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabCommitWithLinkBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabCommitWithLinkBuilder signatureHtml(final String signatureHtml) {
        this.signatureHtml = signatureHtml;
        return this;
    }

    public GitLabCommitWithLinkBuilder prevCommitId(final String prevCommitId) {
        this.prevCommitId = prevCommitId;
        return this;
    }

    public GitLabCommitWithLinkBuilder nextCommitId(final String nextCommitId) {
        this.nextCommitId = nextCommitId;
        return this;
    }

    public GitLabCommitWithLinkBuilder pipelineStatusPath(final String pipelineStatusPath) {
        this.pipelineStatusPath = pipelineStatusPath;
        return this;
    }

    public GitLabCommitWithLink build() {
        return new GitLabCommitWithLink(id, shortId, createdAt, parentIds, title, message, authorName, authorEmail, authoredDate, committerName, committerEmail, committedDate, trailers, extendedTrailers, webUrl, author, authorGravatarUrl, commitUrl, commitPath, descriptionHtml, titleHtml, signatureHtml, prevCommitId, nextCommitId, pipelineStatusPath);
    }
}
