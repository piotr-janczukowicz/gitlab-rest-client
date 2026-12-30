package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRelatedEpicLinksBuilder {

    private String self;
    private String epicIssues;
    private String group;
    private String parent;

    private GitLabRelatedEpicLinksBuilder() {}

    public static GitLabRelatedEpicLinksBuilder builder() {
        return new GitLabRelatedEpicLinksBuilder();
    }

    public static GitLabRelatedEpicLinksBuilder builder(final GitLabRelatedEpicLinks from) {
        return new GitLabRelatedEpicLinksBuilder()
                .self(from.self())
                .epicIssues(from.epicIssues())
                .group(from.group())
                .parent(from.parent());
    }

    public GitLabRelatedEpicLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabRelatedEpicLinksBuilder epicIssues(final String epicIssues) {
        this.epicIssues = epicIssues;
        return this;
    }

    public GitLabRelatedEpicLinksBuilder group(final String group) {
        this.group = group;
        return this;
    }

    public GitLabRelatedEpicLinksBuilder parent(final String parent) {
        this.parent = parent;
        return this;
    }

    public GitLabRelatedEpicLinks build() {
        return new GitLabRelatedEpicLinks(self, epicIssues, group, parent);
    }
}
