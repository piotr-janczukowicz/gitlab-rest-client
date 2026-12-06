package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitSequenceBuilder {

    private Integer count;

    private GitLabCommitSequenceBuilder() {}

    public static GitLabCommitSequenceBuilder builder() {
        return new GitLabCommitSequenceBuilder();
    }

    public static GitLabCommitSequenceBuilder builder(final GitLabCommitSequence from) {
        return new GitLabCommitSequenceBuilder()
                .count(from.count());
    }

    public GitLabCommitSequenceBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabCommitSequence build() {
        return new GitLabCommitSequence(count);
    }
}
