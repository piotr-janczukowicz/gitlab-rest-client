package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasic;

@Generated
public final class GitLabIssueLinkBuilder {

    private Long id;
    private GitLabIssueBasic sourceIssue;
    private GitLabIssueBasic targetIssue;
    private GitLabIssueLinkType linkType;

    private GitLabIssueLinkBuilder() {}

    public static GitLabIssueLinkBuilder builder() {
        return new GitLabIssueLinkBuilder();
    }

    public static GitLabIssueLinkBuilder builder(final GitLabIssueLink from) {
        return new GitLabIssueLinkBuilder()
                .id(from.id())
                .sourceIssue(from.sourceIssue())
                .targetIssue(from.targetIssue())
                .linkType(from.linkType());
    }

    public GitLabIssueLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIssueLinkBuilder sourceIssue(final GitLabIssueBasic sourceIssue) {
        this.sourceIssue = sourceIssue;
        return this;
    }

    public GitLabIssueLinkBuilder targetIssue(final GitLabIssueBasic targetIssue) {
        this.targetIssue = targetIssue;
        return this;
    }

    public GitLabIssueLinkBuilder linkType(final GitLabIssueLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabIssueLink build() {
        return new GitLabIssueLink(id, sourceIssue, targetIssue, linkType);
    }
}
