package io.github.piotr_janczukowicz.gitlab.api.glql;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGlqlPageInfoBuilder {

    private String endCursor;
    private Boolean hasNextPage;
    private Boolean hasPreviousPage;
    private String startCursor;

    private GitLabGlqlPageInfoBuilder() {}

    public static GitLabGlqlPageInfoBuilder builder() {
        return new GitLabGlqlPageInfoBuilder();
    }

    public static GitLabGlqlPageInfoBuilder builder(final GitLabGlqlPageInfo from) {
        return new GitLabGlqlPageInfoBuilder()
                .endCursor(from.endCursor())
                .hasNextPage(from.hasNextPage())
                .hasPreviousPage(from.hasPreviousPage())
                .startCursor(from.startCursor());
    }

    public GitLabGlqlPageInfoBuilder endCursor(final String endCursor) {
        this.endCursor = endCursor;
        return this;
    }

    public GitLabGlqlPageInfoBuilder hasNextPage(final Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitLabGlqlPageInfoBuilder hasPreviousPage(final Boolean hasPreviousPage) {
        this.hasPreviousPage = hasPreviousPage;
        return this;
    }

    public GitLabGlqlPageInfoBuilder startCursor(final String startCursor) {
        this.startCursor = startCursor;
        return this;
    }

    public GitLabGlqlPageInfo build() {
        return new GitLabGlqlPageInfo(endCursor, hasNextPage, hasPreviousPage, startCursor);
    }
}
