package io.github.piotr_janczukowicz.gitlab.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSearchGetSemanticFilterBuilder {

    private String q;
    private String directoryPath;
    private Integer knn;
    private Integer limit;

    private GitLabProjectSearchGetSemanticFilterBuilder() {}

    public static GitLabProjectSearchGetSemanticFilterBuilder builder() {
        return new GitLabProjectSearchGetSemanticFilterBuilder();
    }

    public static GitLabProjectSearchGetSemanticFilterBuilder builder(final GitLabProjectSearchGetSemanticFilter from) {
        return new GitLabProjectSearchGetSemanticFilterBuilder()
                .q(from.q())
                .directoryPath(from.directoryPath())
                .knn(from.knn())
                .limit(from.limit());
    }

    public GitLabProjectSearchGetSemanticFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabProjectSearchGetSemanticFilterBuilder directoryPath(final String directoryPath) {
        this.directoryPath = directoryPath;
        return this;
    }

    public GitLabProjectSearchGetSemanticFilterBuilder knn(final Integer knn) {
        this.knn = knn;
        return this;
    }

    public GitLabProjectSearchGetSemanticFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabProjectSearchGetSemanticFilter build() {
        return new GitLabProjectSearchGetSemanticFilter(q, directoryPath, knn, limit);
    }
}
