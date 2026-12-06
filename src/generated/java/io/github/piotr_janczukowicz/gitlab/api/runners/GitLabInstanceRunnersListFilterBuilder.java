package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceRunnersListFilterBuilder {

    private GitLabInstanceRunnersListScope scope;
    private GitLabInstanceRunnersListType type;
    private Boolean paused;
    private GitLabInstanceRunnersListStatus status;
    private List<String> tagList;
    private String versionPrefix;

    private GitLabInstanceRunnersListFilterBuilder() {}

    public static GitLabInstanceRunnersListFilterBuilder builder() {
        return new GitLabInstanceRunnersListFilterBuilder();
    }

    public static GitLabInstanceRunnersListFilterBuilder builder(final GitLabInstanceRunnersListFilter from) {
        return new GitLabInstanceRunnersListFilterBuilder()
                .scope(from.scope())
                .type(from.type())
                .paused(from.paused())
                .status(from.status())
                .tagList(from.tagList())
                .versionPrefix(from.versionPrefix());
    }

    public GitLabInstanceRunnersListFilterBuilder scope(final GitLabInstanceRunnersListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceRunnersListFilterBuilder type(final GitLabInstanceRunnersListType type) {
        this.type = type;
        return this;
    }

    public GitLabInstanceRunnersListFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabInstanceRunnersListFilterBuilder status(final GitLabInstanceRunnersListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceRunnersListFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabInstanceRunnersListFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabInstanceRunnersListFilter build() {
        return new GitLabInstanceRunnersListFilter(scope, type, paused, status, tagList, versionPrefix);
    }
}
