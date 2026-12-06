package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicIssueLinksBuilder {

    private String self;
    private String notes;
    private String awardEmoji;
    private String project;
    private String closedAsDuplicateOf;

    private GitLabEpicIssueLinksBuilder() {}

    public static GitLabEpicIssueLinksBuilder builder() {
        return new GitLabEpicIssueLinksBuilder();
    }

    public static GitLabEpicIssueLinksBuilder builder(final GitLabEpicIssueLinks from) {
        return new GitLabEpicIssueLinksBuilder()
                .self(from.self())
                .notes(from.notes())
                .awardEmoji(from.awardEmoji())
                .project(from.project())
                .closedAsDuplicateOf(from.closedAsDuplicateOf());
    }

    public GitLabEpicIssueLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabEpicIssueLinksBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabEpicIssueLinksBuilder awardEmoji(final String awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabEpicIssueLinksBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabEpicIssueLinksBuilder closedAsDuplicateOf(final String closedAsDuplicateOf) {
        this.closedAsDuplicateOf = closedAsDuplicateOf;
        return this;
    }

    public GitLabEpicIssueLinks build() {
        return new GitLabEpicIssueLinks(self, notes, awardEmoji, project, closedAsDuplicateOf);
    }
}
