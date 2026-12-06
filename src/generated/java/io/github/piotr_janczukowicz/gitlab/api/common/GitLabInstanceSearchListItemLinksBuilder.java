package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceSearchListItemLinksBuilder {

    private String self;
    private String notes;
    private String awardEmoji;
    private String project;
    private String closedAsDuplicateOf;

    private GitLabInstanceSearchListItemLinksBuilder() {}

    public static GitLabInstanceSearchListItemLinksBuilder builder() {
        return new GitLabInstanceSearchListItemLinksBuilder();
    }

    public static GitLabInstanceSearchListItemLinksBuilder builder(final GitLabInstanceSearchListItemLinks from) {
        return new GitLabInstanceSearchListItemLinksBuilder()
                .self(from.self())
                .notes(from.notes())
                .awardEmoji(from.awardEmoji())
                .project(from.project())
                .closedAsDuplicateOf(from.closedAsDuplicateOf());
    }

    public GitLabInstanceSearchListItemLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabInstanceSearchListItemLinksBuilder notes(final String notes) {
        this.notes = notes;
        return this;
    }

    public GitLabInstanceSearchListItemLinksBuilder awardEmoji(final String awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabInstanceSearchListItemLinksBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabInstanceSearchListItemLinksBuilder closedAsDuplicateOf(final String closedAsDuplicateOf) {
        this.closedAsDuplicateOf = closedAsDuplicateOf;
        return this;
    }

    public GitLabInstanceSearchListItemLinks build() {
        return new GitLabInstanceSearchListItemLinks(self, notes, awardEmoji, project, closedAsDuplicateOf);
    }
}
