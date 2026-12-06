package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicLinksBuilder {

    private String self;
    private String epicIssues;
    private String group;
    private String parent;

    private GitLabEpicLinksBuilder() {}

    public static GitLabEpicLinksBuilder builder() {
        return new GitLabEpicLinksBuilder();
    }

    public static GitLabEpicLinksBuilder builder(final GitLabEpicLinks from) {
        return new GitLabEpicLinksBuilder()
                .self(from.self())
                .epicIssues(from.epicIssues())
                .group(from.group())
                .parent(from.parent());
    }

    public GitLabEpicLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabEpicLinksBuilder epicIssues(final String epicIssues) {
        this.epicIssues = epicIssues;
        return this;
    }

    public GitLabEpicLinksBuilder group(final String group) {
        this.group = group;
        return this;
    }

    public GitLabEpicLinksBuilder parent(final String parent) {
        this.parent = parent;
        return this;
    }

    public GitLabEpicLinks build() {
        return new GitLabEpicLinks(self, epicIssues, group, parent);
    }
}
