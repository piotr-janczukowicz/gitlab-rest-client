package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCodeSnippetsListFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabCodeSnippetsListFilterBuilder() {}

    public static GitLabCodeSnippetsListFilterBuilder builder() {
        return new GitLabCodeSnippetsListFilterBuilder();
    }

    public static GitLabCodeSnippetsListFilterBuilder builder(final GitLabCodeSnippetsListFilter from) {
        return new GitLabCodeSnippetsListFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabCodeSnippetsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCodeSnippetsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCodeSnippetsListFilter build() {
        return new GitLabCodeSnippetsListFilter(createdAfter, createdBefore);
    }
}
