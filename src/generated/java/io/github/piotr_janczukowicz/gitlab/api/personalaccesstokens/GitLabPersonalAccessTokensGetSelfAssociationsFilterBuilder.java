package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder {

    private GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel minAccessLevel;

    private GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder() {}

    public static GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder builder() {
        return new GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder();
    }

    public static GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder builder(final GitLabPersonalAccessTokensGetSelfAssociationsFilter from) {
        return new GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder()
                .minAccessLevel(from.minAccessLevel());
    }

    public GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder minAccessLevel(final GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabPersonalAccessTokensGetSelfAssociationsFilter build() {
        return new GitLabPersonalAccessTokensGetSelfAssociationsFilter(minAccessLevel);
    }
}
