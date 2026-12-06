package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPackageConanRecipeRevisionsBuilder {

    private String reference;
    private List<GitLabPackageConanRevision> revisions;

    private GitLabPackageConanRecipeRevisionsBuilder() {}

    public static GitLabPackageConanRecipeRevisionsBuilder builder() {
        return new GitLabPackageConanRecipeRevisionsBuilder();
    }

    public static GitLabPackageConanRecipeRevisionsBuilder builder(final GitLabPackageConanRecipeRevisions from) {
        return new GitLabPackageConanRecipeRevisionsBuilder()
                .reference(from.reference())
                .revisions(from.revisions());
    }

    public GitLabPackageConanRecipeRevisionsBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabPackageConanRecipeRevisionsBuilder revisions(final List<GitLabPackageConanRevision> revisions) {
        this.revisions = revisions;
        return this;
    }

    public GitLabPackageConanRecipeRevisions build() {
        return new GitLabPackageConanRecipeRevisions(reference, revisions);
    }
}
