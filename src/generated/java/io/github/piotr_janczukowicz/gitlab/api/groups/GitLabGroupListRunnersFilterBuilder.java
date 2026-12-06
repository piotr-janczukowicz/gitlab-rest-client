package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupListRunnersFilterBuilder {

    private GitLabGroupListRunnersType type;
    private Boolean paused;
    private GitLabGroupListRunnersStatus status;
    private List<String> tagList;
    private String versionPrefix;

    private GitLabGroupListRunnersFilterBuilder() {}

    public static GitLabGroupListRunnersFilterBuilder builder() {
        return new GitLabGroupListRunnersFilterBuilder();
    }

    public static GitLabGroupListRunnersFilterBuilder builder(final GitLabGroupListRunnersFilter from) {
        return new GitLabGroupListRunnersFilterBuilder()
                .type(from.type())
                .paused(from.paused())
                .status(from.status())
                .tagList(from.tagList())
                .versionPrefix(from.versionPrefix());
    }

    public GitLabGroupListRunnersFilterBuilder type(final GitLabGroupListRunnersType type) {
        this.type = type;
        return this;
    }

    public GitLabGroupListRunnersFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabGroupListRunnersFilterBuilder status(final GitLabGroupListRunnersStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupListRunnersFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabGroupListRunnersFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabGroupListRunnersFilter build() {
        return new GitLabGroupListRunnersFilter(type, paused, status, tagList, versionPrefix);
    }
}
