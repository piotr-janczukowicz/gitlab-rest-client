package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWithCatalogLinksBuilder {

    private String self;
    private String issues;
    private String mergeRequests;
    private String repoBranches;
    private String labels;
    private String events;
    private String members;
    private String clusterAgents;

    private GitLabProjectWithCatalogLinksBuilder() {}

    public static GitLabProjectWithCatalogLinksBuilder builder() {
        return new GitLabProjectWithCatalogLinksBuilder();
    }

    public static GitLabProjectWithCatalogLinksBuilder builder(final GitLabProjectWithCatalogLinks from) {
        return new GitLabProjectWithCatalogLinksBuilder()
                .self(from.self())
                .issues(from.issues())
                .mergeRequests(from.mergeRequests())
                .repoBranches(from.repoBranches())
                .labels(from.labels())
                .events(from.events())
                .members(from.members())
                .clusterAgents(from.clusterAgents());
    }

    public GitLabProjectWithCatalogLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder mergeRequests(final String mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder repoBranches(final String repoBranches) {
        this.repoBranches = repoBranches;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder events(final String events) {
        this.events = events;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder members(final String members) {
        this.members = members;
        return this;
    }

    public GitLabProjectWithCatalogLinksBuilder clusterAgents(final String clusterAgents) {
        this.clusterAgents = clusterAgents;
        return this;
    }

    public GitLabProjectWithCatalogLinks build() {
        return new GitLabProjectWithCatalogLinks(self, issues, mergeRequests, repoBranches, labels, events, members, clusterAgents);
    }
}
