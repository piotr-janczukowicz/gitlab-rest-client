package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoriesGetCompareFilterBuilder {

    private String from;
    private String to;
    private Long fromProjectId;
    private Boolean straight;
    private Boolean unidiff;

    private GitLabProjectRepositoriesGetCompareFilterBuilder() {}

    public static GitLabProjectRepositoriesGetCompareFilterBuilder builder() {
        return new GitLabProjectRepositoriesGetCompareFilterBuilder();
    }

    public static GitLabProjectRepositoriesGetCompareFilterBuilder builder(final GitLabProjectRepositoriesGetCompareFilter source) {
        return new GitLabProjectRepositoriesGetCompareFilterBuilder()
                .from(source.from())
                .to(source.to())
                .fromProjectId(source.fromProjectId())
                .straight(source.straight())
                .unidiff(source.unidiff());
    }

    public GitLabProjectRepositoriesGetCompareFilterBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesGetCompareFilterBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesGetCompareFilterBuilder fromProjectId(final Long fromProjectId) {
        this.fromProjectId = fromProjectId;
        return this;
    }

    public GitLabProjectRepositoriesGetCompareFilterBuilder straight(final Boolean straight) {
        this.straight = straight;
        return this;
    }

    public GitLabProjectRepositoriesGetCompareFilterBuilder unidiff(final Boolean unidiff) {
        this.unidiff = unidiff;
        return this;
    }

    public GitLabProjectRepositoriesGetCompareFilter build() {
        return new GitLabProjectRepositoriesGetCompareFilter(from, to, fromProjectId, straight, unidiff);
    }
}
