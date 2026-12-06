package io.github.piotr_janczukowicz.gitlab.api.environments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder {

    private Instant before;
    private Integer limit;
    private Boolean dryRun;

    private GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder() {}

    public static GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder() {
        return new GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder();
    }

    public static GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder(final GitLabProjectEnvironmentsDeleteReviewAppFilter from) {
        return new GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder()
                .before(from.before())
                .limit(from.limit())
                .dryRun(from.dryRun());
    }

    public GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder before(final Instant before) {
        this.before = before;
        return this;
    }

    public GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabProjectEnvironmentsDeleteReviewAppFilter build() {
        return new GitLabProjectEnvironmentsDeleteReviewAppFilter(before, limit, dryRun);
    }
}
