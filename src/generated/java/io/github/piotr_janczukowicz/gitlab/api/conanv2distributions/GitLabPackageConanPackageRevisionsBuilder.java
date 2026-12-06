package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPackageConanPackageRevisionsBuilder {

    private String packageReference;
    private List<GitLabPackageConanRevision> revisions;

    private GitLabPackageConanPackageRevisionsBuilder() {}

    public static GitLabPackageConanPackageRevisionsBuilder builder() {
        return new GitLabPackageConanPackageRevisionsBuilder();
    }

    public static GitLabPackageConanPackageRevisionsBuilder builder(final GitLabPackageConanPackageRevisions from) {
        return new GitLabPackageConanPackageRevisionsBuilder()
                .packageReference(from.packageReference())
                .revisions(from.revisions());
    }

    public GitLabPackageConanPackageRevisionsBuilder packageReference(final String packageReference) {
        this.packageReference = packageReference;
        return this;
    }

    public GitLabPackageConanPackageRevisionsBuilder revisions(final List<GitLabPackageConanRevision> revisions) {
        this.revisions = revisions;
        return this;
    }

    public GitLabPackageConanPackageRevisions build() {
        return new GitLabPackageConanPackageRevisions(packageReference, revisions);
    }
}
