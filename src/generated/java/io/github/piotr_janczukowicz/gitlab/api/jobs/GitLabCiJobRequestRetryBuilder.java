package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestRetryBuilder {

    private Integer count;
    private Integer max;
    private List<String> when;
    private List<Integer> exitCodes;

    private GitLabCiJobRequestRetryBuilder() {}

    public static GitLabCiJobRequestRetryBuilder builder() {
        return new GitLabCiJobRequestRetryBuilder();
    }

    public static GitLabCiJobRequestRetryBuilder builder(final GitLabCiJobRequestRetry from) {
        return new GitLabCiJobRequestRetryBuilder()
                .count(from.count())
                .max(from.max())
                .when(from.when())
                .exitCodes(from.exitCodes());
    }

    public GitLabCiJobRequestRetryBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabCiJobRequestRetryBuilder max(final Integer max) {
        this.max = max;
        return this;
    }

    public GitLabCiJobRequestRetryBuilder when(final List<String> when) {
        this.when = when;
        return this;
    }

    public GitLabCiJobRequestRetryBuilder exitCodes(final List<Integer> exitCodes) {
        this.exitCodes = exitCodes;
        return this;
    }

    public GitLabCiJobRequestRetry build() {
        return new GitLabCiJobRequestRetry(count, max, when, exitCodes);
    }
}
