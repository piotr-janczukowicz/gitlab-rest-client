package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRelatedIssueLinksBuilder {

    private String self;
    private String notes;
    private String awardEmoji;
    private String project;
    private String closedAsDuplicateOf;

    private GitLabRelatedIssueLinksBuilder() {}

    public static GitLabRelatedIssueLinksBuilder builder() {
        return new GitLabRelatedIssueLinksBuilder();
    }

    public static GitLabRelatedIssueLinksBuilder builder(final GitLabRelatedIssueLinks from) {
        return new GitLabRelatedIssueLinksBuilder()
                .self(from.self())
                .notes(from.notes())
                .awardEmoji(from.awardEmoji())
                .project(from.project())
                .closedAsDuplicateOf(from.closedAsDuplicateOf());
    }

    public GitLabRelatedIssueLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabRelatedIssueLinksBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabRelatedIssueLinksBuilder awardEmoji(final String awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabRelatedIssueLinksBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabRelatedIssueLinksBuilder closedAsDuplicateOf(final String closedAsDuplicateOf) {
        this.closedAsDuplicateOf = closedAsDuplicateOf;
        return this;
    }

    public GitLabRelatedIssueLinks build() {
        return new GitLabRelatedIssueLinks(self, notes, awardEmoji, project, closedAsDuplicateOf);
    }
}
