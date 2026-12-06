package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAssociationsCountBuilder {

    private Integer groupsCount;
    private Integer projectsCount;
    private Integer issuesCount;
    private Integer mergeRequestsCount;

    private GitLabUserAssociationsCountBuilder() {}

    public static GitLabUserAssociationsCountBuilder builder() {
        return new GitLabUserAssociationsCountBuilder();
    }

    public static GitLabUserAssociationsCountBuilder builder(final GitLabUserAssociationsCount from) {
        return new GitLabUserAssociationsCountBuilder()
                .groupsCount(from.groupsCount())
                .projectsCount(from.projectsCount())
                .issuesCount(from.issuesCount())
                .mergeRequestsCount(from.mergeRequestsCount());
    }

    public GitLabUserAssociationsCountBuilder groupsCount(final Integer groupsCount) {
        this.groupsCount = groupsCount;
        return this;
    }

    public GitLabUserAssociationsCountBuilder projectsCount(final Integer projectsCount) {
        this.projectsCount = projectsCount;
        return this;
    }

    public GitLabUserAssociationsCountBuilder issuesCount(final Integer issuesCount) {
        this.issuesCount = issuesCount;
        return this;
    }

    public GitLabUserAssociationsCountBuilder mergeRequestsCount(final Integer mergeRequestsCount) {
        this.mergeRequestsCount = mergeRequestsCount;
        return this;
    }

    public GitLabUserAssociationsCount build() {
        return new GitLabUserAssociationsCount(groupsCount, projectsCount, issuesCount, mergeRequestsCount);
    }
}
