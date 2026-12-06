package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.OffsetDateTime;
import java.util.List;

@Generated
public final class GitLabBlameRangeCommitBuilder {

    private String id;
    private List<String> parentIds;
    private String message;
    private OffsetDateTime authoredDate;
    private String authorName;
    private String authorEmail;
    private OffsetDateTime committedDate;
    private String committerName;
    private String committerEmail;

    private GitLabBlameRangeCommitBuilder() {}

    public static GitLabBlameRangeCommitBuilder builder() {
        return new GitLabBlameRangeCommitBuilder();
    }

    public static GitLabBlameRangeCommitBuilder builder(final GitLabBlameRangeCommit from) {
        return new GitLabBlameRangeCommitBuilder()
                .id(from.id())
                .parentIds(from.parentIds())
                .message(from.message())
                .authoredDate(from.authoredDate())
                .authorName(from.authorName())
                .authorEmail(from.authorEmail())
                .committedDate(from.committedDate())
                .committerName(from.committerName())
                .committerEmail(from.committerEmail());
    }

    public GitLabBlameRangeCommitBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBlameRangeCommitBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabBlameRangeCommitBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabBlameRangeCommitBuilder authoredDate(final OffsetDateTime authoredDate) {
        this.authoredDate = authoredDate;
        return this;
    }

    public GitLabBlameRangeCommitBuilder authorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }

    public GitLabBlameRangeCommitBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitLabBlameRangeCommitBuilder committedDate(final OffsetDateTime committedDate) {
        this.committedDate = committedDate;
        return this;
    }

    public GitLabBlameRangeCommitBuilder committerName(final String committerName) {
        this.committerName = committerName;
        return this;
    }

    public GitLabBlameRangeCommitBuilder committerEmail(final String committerEmail) {
        this.committerEmail = committerEmail;
        return this;
    }

    public GitLabBlameRangeCommit build() {
        return new GitLabBlameRangeCommit(id, parentIds, message, authoredDate, authorName, authorEmail, committedDate, committerName, committerEmail);
    }
}
