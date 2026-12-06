package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWithAccessAndCatalogLinksBuilder {

    private String self;
    private String issues;
    private String mergeRequests;
    private String repoBranches;
    private String labels;
    private String events;
    private String members;
    private String clusterAgents;

    private GitLabProjectWithAccessAndCatalogLinksBuilder() {}

    public static GitLabProjectWithAccessAndCatalogLinksBuilder builder() {
        return new GitLabProjectWithAccessAndCatalogLinksBuilder();
    }

    public static GitLabProjectWithAccessAndCatalogLinksBuilder builder(final GitLabProjectWithAccessAndCatalogLinks from) {
        return new GitLabProjectWithAccessAndCatalogLinksBuilder()
                .self(from.self())
                .issues(from.issues())
                .mergeRequests(from.mergeRequests())
                .repoBranches(from.repoBranches())
                .labels(from.labels())
                .events(from.events())
                .members(from.members())
                .clusterAgents(from.clusterAgents());
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder mergeRequests(final String mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder repoBranches(final String repoBranches) {
        this.repoBranches = repoBranches;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder events(final String events) {
        this.events = events;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder members(final String members) {
        this.members = members;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinksBuilder clusterAgents(final String clusterAgents) {
        this.clusterAgents = clusterAgents;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogLinks build() {
        return new GitLabProjectWithAccessAndCatalogLinks(self, issues, mergeRequests, repoBranches, labels, events, members, clusterAgents);
    }
}
