package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestReviewerBuilder {

    private GitLabUserBasic user;
    private String state;
    private Instant createdAt;

    private GitLabMergeRequestReviewerBuilder() {}

    public static GitLabMergeRequestReviewerBuilder builder() {
        return new GitLabMergeRequestReviewerBuilder();
    }

    public static GitLabMergeRequestReviewerBuilder builder(final GitLabMergeRequestReviewer from) {
        return new GitLabMergeRequestReviewerBuilder()
                .user(from.user())
                .state(from.state())
                .createdAt(from.createdAt());
    }

    public GitLabMergeRequestReviewerBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabMergeRequestReviewerBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestReviewerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestReviewer build() {
        return new GitLabMergeRequestReviewer(user, state, createdAt);
    }
}
