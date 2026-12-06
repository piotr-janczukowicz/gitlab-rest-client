package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRunnersListFilterBuilder {

    private GitLabProjectRunnersListScope scope;
    private GitLabProjectRunnersListType type;
    private Boolean paused;
    private GitLabProjectRunnersListStatus status;
    private List<String> tagList;
    private String versionPrefix;

    private GitLabProjectRunnersListFilterBuilder() {}

    public static GitLabProjectRunnersListFilterBuilder builder() {
        return new GitLabProjectRunnersListFilterBuilder();
    }

    public static GitLabProjectRunnersListFilterBuilder builder(final GitLabProjectRunnersListFilter from) {
        return new GitLabProjectRunnersListFilterBuilder()
                .scope(from.scope())
                .type(from.type())
                .paused(from.paused())
                .status(from.status())
                .tagList(from.tagList())
                .versionPrefix(from.versionPrefix());
    }

    public GitLabProjectRunnersListFilterBuilder scope(final GitLabProjectRunnersListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectRunnersListFilterBuilder type(final GitLabProjectRunnersListType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectRunnersListFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabProjectRunnersListFilterBuilder status(final GitLabProjectRunnersListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectRunnersListFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectRunnersListFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabProjectRunnersListFilter build() {
        return new GitLabProjectRunnersListFilter(scope, type, paused, status, tagList, versionPrefix);
    }
}
