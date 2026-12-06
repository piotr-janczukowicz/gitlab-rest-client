package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCodeSnippetsListPublicFilterBuilder {

    private Instant createdAfter;
    private Instant createdBefore;

    private GitLabCodeSnippetsListPublicFilterBuilder() {}

    public static GitLabCodeSnippetsListPublicFilterBuilder builder() {
        return new GitLabCodeSnippetsListPublicFilterBuilder();
    }

    public static GitLabCodeSnippetsListPublicFilterBuilder builder(final GitLabCodeSnippetsListPublicFilter from) {
        return new GitLabCodeSnippetsListPublicFilterBuilder()
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore());
    }

    public GitLabCodeSnippetsListPublicFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabCodeSnippetsListPublicFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabCodeSnippetsListPublicFilter build() {
        return new GitLabCodeSnippetsListPublicFilter(createdAfter, createdBefore);
    }
}
