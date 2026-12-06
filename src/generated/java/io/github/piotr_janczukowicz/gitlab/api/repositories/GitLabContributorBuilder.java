package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContributorBuilder {

    private String name;
    private String email;
    private Integer commits;
    private Integer additions;
    private Integer deletions;

    private GitLabContributorBuilder() {}

    public static GitLabContributorBuilder builder() {
        return new GitLabContributorBuilder();
    }

    public static GitLabContributorBuilder builder(final GitLabContributor from) {
        return new GitLabContributorBuilder()
                .name(from.name())
                .email(from.email())
                .commits(from.commits())
                .additions(from.additions())
                .deletions(from.deletions());
    }

    public GitLabContributorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContributorBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabContributorBuilder commits(final Integer commits) {
        this.commits = commits;
        return this;
    }

    public GitLabContributorBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitLabContributorBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitLabContributor build() {
        return new GitLabContributor(name, email, commits, additions, deletions);
    }
}
