package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTaskCompletionStatusBuilder {

    private Integer count;
    private Integer completedCount;

    private GitLabTaskCompletionStatusBuilder() {}

    public static GitLabTaskCompletionStatusBuilder builder() {
        return new GitLabTaskCompletionStatusBuilder();
    }

    public static GitLabTaskCompletionStatusBuilder builder(final GitLabTaskCompletionStatus from) {
        return new GitLabTaskCompletionStatusBuilder()
                .count(from.count())
                .completedCount(from.completedCount());
    }

    public GitLabTaskCompletionStatusBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabTaskCompletionStatusBuilder completedCount(final Integer completedCount) {
        this.completedCount = completedCount;
        return this;
    }

    public GitLabTaskCompletionStatus build() {
        return new GitLabTaskCompletionStatus(count, completedCount);
    }
}
