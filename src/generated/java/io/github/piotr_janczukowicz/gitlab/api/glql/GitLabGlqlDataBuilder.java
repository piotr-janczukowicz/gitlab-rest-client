package io.github.piotr_janczukowicz.gitlab.api.glql;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGlqlDataBuilder {

    private Integer count;
    private GitLabGlqlPageInfo pageInfo;

    private GitLabGlqlDataBuilder() {}

    public static GitLabGlqlDataBuilder builder() {
        return new GitLabGlqlDataBuilder();
    }

    public static GitLabGlqlDataBuilder builder(final GitLabGlqlData from) {
        return new GitLabGlqlDataBuilder()
                .count(from.count())
                .pageInfo(from.pageInfo());
    }

    public GitLabGlqlDataBuilder count(final Integer count) {
        this.count = count;
        return this;
    }

    public GitLabGlqlDataBuilder pageInfo(final GitLabGlqlPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }

    public GitLabGlqlData build() {
        return new GitLabGlqlData(count, pageInfo);
    }
}
