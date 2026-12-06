package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWithAccessLinksBuilder {

    private String self;
    private String issues;
    private String mergeRequests;
    private String repoBranches;
    private String labels;
    private String events;
    private String members;
    private String clusterAgents;

    private GitLabProjectWithAccessLinksBuilder() {}

    public static GitLabProjectWithAccessLinksBuilder builder() {
        return new GitLabProjectWithAccessLinksBuilder();
    }

    public static GitLabProjectWithAccessLinksBuilder builder(final GitLabProjectWithAccessLinks from) {
        return new GitLabProjectWithAccessLinksBuilder()
                .self(from.self())
                .issues(from.issues())
                .mergeRequests(from.mergeRequests())
                .repoBranches(from.repoBranches())
                .labels(from.labels())
                .events(from.events())
                .members(from.members())
                .clusterAgents(from.clusterAgents());
    }

    public GitLabProjectWithAccessLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder mergeRequests(final String mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder repoBranches(final String repoBranches) {
        this.repoBranches = repoBranches;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder events(final String events) {
        this.events = events;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder members(final String members) {
        this.members = members;
        return this;
    }

    public GitLabProjectWithAccessLinksBuilder clusterAgents(final String clusterAgents) {
        this.clusterAgents = clusterAgents;
        return this;
    }

    public GitLabProjectWithAccessLinks build() {
        return new GitLabProjectWithAccessLinks(self, issues, mergeRequests, repoBranches, labels, events, members, clusterAgents);
    }
}
