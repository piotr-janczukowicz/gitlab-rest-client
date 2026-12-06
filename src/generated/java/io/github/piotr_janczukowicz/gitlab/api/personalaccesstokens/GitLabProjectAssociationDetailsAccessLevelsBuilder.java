package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAssociationDetailsAccessLevelsBuilder {

    private Integer projectAccessLevel;
    private Integer groupAccessLevel;

    private GitLabProjectAssociationDetailsAccessLevelsBuilder() {}

    public static GitLabProjectAssociationDetailsAccessLevelsBuilder builder() {
        return new GitLabProjectAssociationDetailsAccessLevelsBuilder();
    }

    public static GitLabProjectAssociationDetailsAccessLevelsBuilder builder(final GitLabProjectAssociationDetailsAccessLevels from) {
        return new GitLabProjectAssociationDetailsAccessLevelsBuilder()
                .projectAccessLevel(from.projectAccessLevel())
                .groupAccessLevel(from.groupAccessLevel());
    }

    public GitLabProjectAssociationDetailsAccessLevelsBuilder projectAccessLevel(final Integer projectAccessLevel) {
        this.projectAccessLevel = projectAccessLevel;
        return this;
    }

    public GitLabProjectAssociationDetailsAccessLevelsBuilder groupAccessLevel(final Integer groupAccessLevel) {
        this.groupAccessLevel = groupAccessLevel;
        return this;
    }

    public GitLabProjectAssociationDetailsAccessLevels build() {
        return new GitLabProjectAssociationDetailsAccessLevels(projectAccessLevel, groupAccessLevel);
    }
}
