package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCodeSnippetsListAllFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;
    private String repositoryStorage;

    private GitLabCodeSnippetsListAllFilterBuilder() {}

    public static GitLabCodeSnippetsListAllFilterBuilder builder() {
        return new GitLabCodeSnippetsListAllFilterBuilder();
    }

    public static GitLabCodeSnippetsListAllFilterBuilder builder(final GitLabCodeSnippetsListAllFilter from) {
        return new GitLabCodeSnippetsListAllFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .repositoryStorage(from.repositoryStorage());
    }

    public GitLabCodeSnippetsListAllFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCodeSnippetsListAllFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCodeSnippetsListAllFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabCodeSnippetsListAllFilter build() {
        return new GitLabCodeSnippetsListAllFilter(createdAfter, createdBefore, repositoryStorage);
    }
}
