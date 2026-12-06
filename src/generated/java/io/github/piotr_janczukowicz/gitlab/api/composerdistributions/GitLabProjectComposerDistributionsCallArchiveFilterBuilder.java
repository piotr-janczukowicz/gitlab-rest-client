package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComposerDistributionsCallArchiveFilterBuilder {

    private String sha;

    private GitLabProjectComposerDistributionsCallArchiveFilterBuilder() {}

    public static GitLabProjectComposerDistributionsCallArchiveFilterBuilder builder() {
        return new GitLabProjectComposerDistributionsCallArchiveFilterBuilder();
    }

    public static GitLabProjectComposerDistributionsCallArchiveFilterBuilder builder(final GitLabProjectComposerDistributionsCallArchiveFilter from) {
        return new GitLabProjectComposerDistributionsCallArchiveFilterBuilder()
                .sha(from.sha());
    }

    public GitLabProjectComposerDistributionsCallArchiveFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectComposerDistributionsCallArchiveFilter build() {
        return new GitLabProjectComposerDistributionsCallArchiveFilter(sha);
    }
}
