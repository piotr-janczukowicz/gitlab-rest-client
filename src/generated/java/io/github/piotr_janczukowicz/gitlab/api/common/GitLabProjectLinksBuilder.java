package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLinksBuilder {

    private String self;
    private String issues;
    private String mergeRequests;
    private String repoBranches;
    private String labels;
    private String events;
    private String members;
    private String clusterAgents;

    private GitLabProjectLinksBuilder() {}

    public static GitLabProjectLinksBuilder builder() {
        return new GitLabProjectLinksBuilder();
    }

    public static GitLabProjectLinksBuilder builder(final GitLabProjectLinks from) {
        return new GitLabProjectLinksBuilder()
                .self(from.self())
                .issues(from.issues())
                .mergeRequests(from.mergeRequests())
                .repoBranches(from.repoBranches())
                .labels(from.labels())
                .events(from.events())
                .members(from.members())
                .clusterAgents(from.clusterAgents());
    }

    public GitLabProjectLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabProjectLinksBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitLabProjectLinksBuilder mergeRequests(final String mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabProjectLinksBuilder repoBranches(final String repoBranches) {
        this.repoBranches = repoBranches;
        return this;
    }

    public GitLabProjectLinksBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectLinksBuilder events(final String events) {
        this.events = events;
        return this;
    }

    public GitLabProjectLinksBuilder members(final String members) {
        this.members = members;
        return this;
    }

    public GitLabProjectLinksBuilder clusterAgents(final String clusterAgents) {
        this.clusterAgents = clusterAgents;
        return this;
    }

    public GitLabProjectLinks build() {
        return new GitLabProjectLinks(self, issues, mergeRequests, repoBranches, labels, events, members, clusterAgents);
    }
}
