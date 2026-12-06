package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacesGetExistsFilterBuilder {

    private Long parentId;

    private GitLabNamespacesGetExistsFilterBuilder() {}

    public static GitLabNamespacesGetExistsFilterBuilder builder() {
        return new GitLabNamespacesGetExistsFilterBuilder();
    }

    public static GitLabNamespacesGetExistsFilterBuilder builder(final GitLabNamespacesGetExistsFilter from) {
        return new GitLabNamespacesGetExistsFilterBuilder()
                .parentId(from.parentId());
    }

    public GitLabNamespacesGetExistsFilterBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabNamespacesGetExistsFilter build() {
        return new GitLabNamespacesGetExistsFilter(parentId);
    }
}
