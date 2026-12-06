package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenAssociationsBuilder {

    private List<GitLabGroupAssociationDetails> groups;
    private List<GitLabProjectAssociationDetails> projects;

    private GitLabPersonalAccessTokenAssociationsBuilder() {}

    public static GitLabPersonalAccessTokenAssociationsBuilder builder() {
        return new GitLabPersonalAccessTokenAssociationsBuilder();
    }

    public static GitLabPersonalAccessTokenAssociationsBuilder builder(final GitLabPersonalAccessTokenAssociations from) {
        return new GitLabPersonalAccessTokenAssociationsBuilder()
                .groups(from.groups())
                .projects(from.projects());
    }

    public GitLabPersonalAccessTokenAssociationsBuilder groups(final List<GitLabGroupAssociationDetails> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabPersonalAccessTokenAssociationsBuilder projects(final List<GitLabProjectAssociationDetails> projects) {
        this.projects = projects;
        return this;
    }

    public GitLabPersonalAccessTokenAssociations build() {
        return new GitLabPersonalAccessTokenAssociations(groups, projects);
    }
}
