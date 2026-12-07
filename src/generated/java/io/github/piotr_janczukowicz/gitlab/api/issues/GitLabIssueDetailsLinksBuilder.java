package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueDetailsLinksBuilder {

    private String self;
    private String notes;
    private String awardEmoji;
    private String project;
    private String closedAsDuplicateOf;

    private GitLabIssueDetailsLinksBuilder() {}

    public static GitLabIssueDetailsLinksBuilder builder() {
        return new GitLabIssueDetailsLinksBuilder();
    }

    public static GitLabIssueDetailsLinksBuilder builder(final GitLabIssueDetailsLinks from) {
        return new GitLabIssueDetailsLinksBuilder()
                .self(from.self())
                .notes(from.notes())
                .awardEmoji(from.awardEmoji())
                .project(from.project())
                .closedAsDuplicateOf(from.closedAsDuplicateOf());
    }

    public GitLabIssueDetailsLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabIssueDetailsLinksBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabIssueDetailsLinksBuilder awardEmoji(final String awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabIssueDetailsLinksBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabIssueDetailsLinksBuilder closedAsDuplicateOf(final String closedAsDuplicateOf) {
        this.closedAsDuplicateOf = closedAsDuplicateOf;
        return this;
    }

    public GitLabIssueDetailsLinks build() {
        return new GitLabIssueDetailsLinks(self, notes, awardEmoji, project, closedAsDuplicateOf);
    }
}
