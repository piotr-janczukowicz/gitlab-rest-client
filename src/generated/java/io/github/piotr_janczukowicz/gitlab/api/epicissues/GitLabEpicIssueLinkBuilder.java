package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueBasic;

@Generated
public final class GitLabEpicIssueLinkBuilder {

    private Long id;
    private Integer relativePosition;
    private GitLabEpic epic;
    private GitLabIssueBasic issue;

    private GitLabEpicIssueLinkBuilder() {}

    public static GitLabEpicIssueLinkBuilder builder() {
        return new GitLabEpicIssueLinkBuilder();
    }

    public static GitLabEpicIssueLinkBuilder builder(final GitLabEpicIssueLink from) {
        return new GitLabEpicIssueLinkBuilder()
                .id(from.id())
                .relativePosition(from.relativePosition())
                .epic(from.epic())
                .issue(from.issue());
    }

    public GitLabEpicIssueLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicIssueLinkBuilder relativePosition(final Integer relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabEpicIssueLinkBuilder epic(final GitLabEpic epic) {
        this.epic = epic;
        return this;
    }

    public GitLabEpicIssueLinkBuilder issue(final GitLabIssueBasic issue) {
        this.issue = issue;
        return this;
    }

    public GitLabEpicIssueLink build() {
        return new GitLabEpicIssueLink(id, relativePosition, epic, issue);
    }
}
