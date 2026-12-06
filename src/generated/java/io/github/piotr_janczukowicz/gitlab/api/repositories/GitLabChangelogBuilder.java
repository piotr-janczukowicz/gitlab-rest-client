package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabChangelogBuilder {

    private String notes;

    private GitLabChangelogBuilder() {}

    public static GitLabChangelogBuilder builder() {
        return new GitLabChangelogBuilder();
    }

    public static GitLabChangelogBuilder builder(final GitLabChangelog from) {
        return new GitLabChangelogBuilder()
                .notes(from.notes());
    }

    public GitLabChangelogBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabChangelog build() {
        return new GitLabChangelog(notes);
    }
}
