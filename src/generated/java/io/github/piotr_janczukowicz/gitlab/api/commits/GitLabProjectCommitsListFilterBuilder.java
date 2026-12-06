package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectCommitsListFilterBuilder {

    private String refName;
    private Instant since;
    private Instant until;
    private String path;
    private Boolean follow;
    private String author;
    private Boolean all;
    private Boolean withStats;
    private Boolean firstParent;
    private GitLabProjectCommitsListOrder order;
    private Boolean trailers;
    private String pageToken;

    private GitLabProjectCommitsListFilterBuilder() {}

    public static GitLabProjectCommitsListFilterBuilder builder() {
        return new GitLabProjectCommitsListFilterBuilder();
    }

    public static GitLabProjectCommitsListFilterBuilder builder(final GitLabProjectCommitsListFilter from) {
        return new GitLabProjectCommitsListFilterBuilder()
                .refName(from.refName())
                .since(from.since())
                .until(from.until())
                .path(from.path())
                .follow(from.follow())
                .author(from.author())
                .all(from.all())
                .withStats(from.withStats())
                .firstParent(from.firstParent())
                .order(from.order())
                .trailers(from.trailers())
                .pageToken(from.pageToken());
    }

    public GitLabProjectCommitsListFilterBuilder refName(final String refName) {
        this.refName = refName;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder follow(final Boolean follow) {
        this.follow = follow;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder author(final String author) {
        this.author = author;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder all(final Boolean all) {
        this.all = all;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder withStats(final Boolean withStats) {
        this.withStats = withStats;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder firstParent(final Boolean firstParent) {
        this.firstParent = firstParent;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder order(final GitLabProjectCommitsListOrder order) {
        this.order = order;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder trailers(final Boolean trailers) {
        this.trailers = trailers;
        return this;
    }

    public GitLabProjectCommitsListFilterBuilder pageToken(final String pageToken) {
        this.pageToken = pageToken;
        return this;
    }

    public GitLabProjectCommitsListFilter build() {
        return new GitLabProjectCommitsListFilter(refName, since, until, path, follow, author, all, withStats, firstParent, order, trailers, pageToken);
    }
}
