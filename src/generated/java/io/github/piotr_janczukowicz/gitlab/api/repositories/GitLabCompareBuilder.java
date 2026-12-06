package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDiff;
import java.util.List;

@Generated
public final class GitLabCompareBuilder {

    private GitLabCommit commit;
    private List<GitLabCommit> commits;
    private List<GitLabDiff> diffs;
    private Boolean compareTimeout;
    private Boolean compareSameRef;
    private String webUrl;

    private GitLabCompareBuilder() {}

    public static GitLabCompareBuilder builder() {
        return new GitLabCompareBuilder();
    }

    public static GitLabCompareBuilder builder(final GitLabCompare from) {
        return new GitLabCompareBuilder()
                .commit(from.commit())
                .commits(from.commits())
                .diffs(from.diffs())
                .compareTimeout(from.compareTimeout())
                .compareSameRef(from.compareSameRef())
                .webUrl(from.webUrl());
    }

    public GitLabCompareBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabCompareBuilder commits(final List<GitLabCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitLabCompareBuilder diffs(final List<GitLabDiff> diffs) {
        this.diffs = diffs;
        return this;
    }

    public GitLabCompareBuilder compareTimeout(final Boolean compareTimeout) {
        this.compareTimeout = compareTimeout;
        return this;
    }

    public GitLabCompareBuilder compareSameRef(final Boolean compareSameRef) {
        this.compareSameRef = compareSameRef;
        return this;
    }

    public GitLabCompareBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCompare build() {
        return new GitLabCompare(commit, commits, diffs, compareTimeout, compareSameRef, webUrl);
    }
}
