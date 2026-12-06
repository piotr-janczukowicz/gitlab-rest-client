package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryHealthLastFullRepackBuilder {

    private Integer seconds;
    private Integer nanos;

    private GitLabRepositoryHealthLastFullRepackBuilder() {}

    public static GitLabRepositoryHealthLastFullRepackBuilder builder() {
        return new GitLabRepositoryHealthLastFullRepackBuilder();
    }

    public static GitLabRepositoryHealthLastFullRepackBuilder builder(final GitLabRepositoryHealthLastFullRepack from) {
        return new GitLabRepositoryHealthLastFullRepackBuilder()
                .seconds(from.seconds())
                .nanos(from.nanos());
    }

    public GitLabRepositoryHealthLastFullRepackBuilder seconds(final Integer seconds) {
        this.seconds = seconds;
        return this;
    }

    public GitLabRepositoryHealthLastFullRepackBuilder nanos(final Integer nanos) {
        this.nanos = nanos;
        return this;
    }

    public GitLabRepositoryHealthLastFullRepack build() {
        return new GitLabRepositoryHealthLastFullRepack(seconds, nanos);
    }
}
