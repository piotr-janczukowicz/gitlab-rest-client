package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetSnapshotFilterBuilder {

    private Boolean wiki;

    private GitLabProjectGetSnapshotFilterBuilder() {}

    public static GitLabProjectGetSnapshotFilterBuilder builder() {
        return new GitLabProjectGetSnapshotFilterBuilder();
    }

    public static GitLabProjectGetSnapshotFilterBuilder builder(final GitLabProjectGetSnapshotFilter from) {
        return new GitLabProjectGetSnapshotFilterBuilder()
                .wiki(from.wiki());
    }

    public GitLabProjectGetSnapshotFilterBuilder wiki(final Boolean wiki) {
        this.wiki = wiki;
        return this;
    }

    public GitLabProjectGetSnapshotFilter build() {
        return new GitLabProjectGetSnapshotFilter(wiki);
    }
}
