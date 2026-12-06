package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;

@Generated
public final class GitLabBranchBuilder {

    private String name;
    private GitLabCommit commit;
    private Boolean merged;
    private Boolean isProtected;
    private Boolean developersCanPush;
    private Boolean developersCanMerge;
    private Boolean canPush;
    private Boolean isDefault;
    private String webUrl;

    private GitLabBranchBuilder() {}

    public static GitLabBranchBuilder builder() {
        return new GitLabBranchBuilder();
    }

    public static GitLabBranchBuilder builder(final GitLabBranch from) {
        return new GitLabBranchBuilder()
                .name(from.name())
                .commit(from.commit())
                .merged(from.merged())
                .isProtected(from.isProtected())
                .developersCanPush(from.developersCanPush())
                .developersCanMerge(from.developersCanMerge())
                .canPush(from.canPush())
                .isDefault(from.isDefault())
                .webUrl(from.webUrl());
    }

    public GitLabBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabBranchBuilder merged(final Boolean merged) {
        this.merged = merged;
        return this;
    }

    public GitLabBranchBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabBranchBuilder developersCanPush(final Boolean developersCanPush) {
        this.developersCanPush = developersCanPush;
        return this;
    }

    public GitLabBranchBuilder developersCanMerge(final Boolean developersCanMerge) {
        this.developersCanMerge = developersCanMerge;
        return this;
    }

    public GitLabBranchBuilder canPush(final Boolean canPush) {
        this.canPush = canPush;
        return this;
    }

    public GitLabBranchBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitLabBranchBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabBranch build() {
        return new GitLabBranch(name, commit, merged, isProtected, developersCanPush, developersCanMerge, canPush, isDefault, webUrl);
    }
}
