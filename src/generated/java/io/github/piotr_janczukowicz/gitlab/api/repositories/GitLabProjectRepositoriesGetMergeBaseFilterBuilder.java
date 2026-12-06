package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRepositoriesGetMergeBaseFilterBuilder {

    private List<String> refs;

    private GitLabProjectRepositoriesGetMergeBaseFilterBuilder() {}

    public static GitLabProjectRepositoriesGetMergeBaseFilterBuilder builder() {
        return new GitLabProjectRepositoriesGetMergeBaseFilterBuilder();
    }

    public static GitLabProjectRepositoriesGetMergeBaseFilterBuilder builder(final GitLabProjectRepositoriesGetMergeBaseFilter from) {
        return new GitLabProjectRepositoriesGetMergeBaseFilterBuilder()
                .refs(from.refs());
    }

    public GitLabProjectRepositoriesGetMergeBaseFilterBuilder refs(final List<String> refs) {
        this.refs = refs;
        return this;
    }

    public GitLabProjectRepositoriesGetMergeBaseFilter build() {
        return new GitLabProjectRepositoriesGetMergeBaseFilter(refs);
    }
}
