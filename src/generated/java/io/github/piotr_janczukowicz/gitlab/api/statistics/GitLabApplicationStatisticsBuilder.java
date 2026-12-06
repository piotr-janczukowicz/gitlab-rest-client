package io.github.piotr_janczukowicz.gitlab.api.statistics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationStatisticsBuilder {

    private Integer forks;
    private Integer issues;
    private Integer mergeRequests;
    private Integer notes;
    private Integer snippets;
    private Integer sshKeys;
    private Integer milestones;
    private Integer users;
    private Integer projects;
    private Integer groups;
    private Integer activeUsers;

    private GitLabApplicationStatisticsBuilder() {}

    public static GitLabApplicationStatisticsBuilder builder() {
        return new GitLabApplicationStatisticsBuilder();
    }

    public static GitLabApplicationStatisticsBuilder builder(final GitLabApplicationStatistics from) {
        return new GitLabApplicationStatisticsBuilder()
                .forks(from.forks())
                .issues(from.issues())
                .mergeRequests(from.mergeRequests())
                .notes(from.notes())
                .snippets(from.snippets())
                .sshKeys(from.sshKeys())
                .milestones(from.milestones())
                .users(from.users())
                .projects(from.projects())
                .groups(from.groups())
                .activeUsers(from.activeUsers());
    }

    public GitLabApplicationStatisticsBuilder forks(final Integer forks) {
        this.forks = forks;
        return this;
    }

    public GitLabApplicationStatisticsBuilder issues(final Integer issues) {
        this.issues = issues;
        return this;
    }

    public GitLabApplicationStatisticsBuilder mergeRequests(final Integer mergeRequests) {
        this.mergeRequests = mergeRequests;
        return this;
    }

    public GitLabApplicationStatisticsBuilder notes(final Integer notes) {
        this.notes = notes;
        return this;
    }

    public GitLabApplicationStatisticsBuilder snippets(final Integer snippets) {
        this.snippets = snippets;
        return this;
    }

    public GitLabApplicationStatisticsBuilder sshKeys(final Integer sshKeys) {
        this.sshKeys = sshKeys;
        return this;
    }

    public GitLabApplicationStatisticsBuilder milestones(final Integer milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabApplicationStatisticsBuilder users(final Integer users) {
        this.users = users;
        return this;
    }

    public GitLabApplicationStatisticsBuilder projects(final Integer projects) {
        this.projects = projects;
        return this;
    }

    public GitLabApplicationStatisticsBuilder groups(final Integer groups) {
        this.groups = groups;
        return this;
    }

    public GitLabApplicationStatisticsBuilder activeUsers(final Integer activeUsers) {
        this.activeUsers = activeUsers;
        return this;
    }

    public GitLabApplicationStatistics build() {
        return new GitLabApplicationStatistics(forks, issues, mergeRequests, notes, snippets, sshKeys, milestones, users, projects, groups, activeUsers);
    }
}
