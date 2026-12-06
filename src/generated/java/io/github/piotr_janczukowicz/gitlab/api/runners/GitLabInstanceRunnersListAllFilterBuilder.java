package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceRunnersListAllFilterBuilder {

    private GitLabInstanceRunnersListAllScope scope;
    private GitLabInstanceRunnersListAllType type;
    private Boolean paused;
    private GitLabInstanceRunnersListAllStatus status;
    private List<String> tagList;
    private String versionPrefix;

    private GitLabInstanceRunnersListAllFilterBuilder() {}

    public static GitLabInstanceRunnersListAllFilterBuilder builder() {
        return new GitLabInstanceRunnersListAllFilterBuilder();
    }

    public static GitLabInstanceRunnersListAllFilterBuilder builder(final GitLabInstanceRunnersListAllFilter from) {
        return new GitLabInstanceRunnersListAllFilterBuilder()
                .scope(from.scope())
                .type(from.type())
                .paused(from.paused())
                .status(from.status())
                .tagList(from.tagList())
                .versionPrefix(from.versionPrefix());
    }

    public GitLabInstanceRunnersListAllFilterBuilder scope(final GitLabInstanceRunnersListAllScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceRunnersListAllFilterBuilder type(final GitLabInstanceRunnersListAllType type) {
        this.type = type;
        return this;
    }

    public GitLabInstanceRunnersListAllFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabInstanceRunnersListAllFilterBuilder status(final GitLabInstanceRunnersListAllStatus status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceRunnersListAllFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabInstanceRunnersListAllFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabInstanceRunnersListAllFilter build() {
        return new GitLabInstanceRunnersListAllFilter(scope, type, paused, status, tagList, versionPrefix);
    }
}
