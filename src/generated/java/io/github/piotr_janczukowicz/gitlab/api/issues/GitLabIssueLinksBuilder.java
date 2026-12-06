package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueLinksBuilder {

    private String self;
    private String notes;
    private String awardEmoji;
    private String project;
    private String closedAsDuplicateOf;

    private GitLabIssueLinksBuilder() {}

    public static GitLabIssueLinksBuilder builder() {
        return new GitLabIssueLinksBuilder();
    }

    public static GitLabIssueLinksBuilder builder(final GitLabIssueLinks from) {
        return new GitLabIssueLinksBuilder()
                .self(from.self())
                .notes(from.notes())
                .awardEmoji(from.awardEmoji())
                .project(from.project())
                .closedAsDuplicateOf(from.closedAsDuplicateOf());
    }

    public GitLabIssueLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabIssueLinksBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabIssueLinksBuilder awardEmoji(final String awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabIssueLinksBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabIssueLinksBuilder closedAsDuplicateOf(final String closedAsDuplicateOf) {
        this.closedAsDuplicateOf = closedAsDuplicateOf;
        return this;
    }

    public GitLabIssueLinks build() {
        return new GitLabIssueLinks(self, notes, awardEmoji, project, closedAsDuplicateOf);
    }
}
