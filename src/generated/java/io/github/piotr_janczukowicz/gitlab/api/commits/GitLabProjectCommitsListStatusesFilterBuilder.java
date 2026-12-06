package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCommitsListStatusesFilterBuilder {

    private String ref;
    private String stage;
    private String name;
    private Long pipelineId;
    private Boolean all;
    private GitLabProjectCommitsListStatusesOrderBy orderBy;
    private GitLabProjectCommitsListStatusesSort sort;

    private GitLabProjectCommitsListStatusesFilterBuilder() {}

    public static GitLabProjectCommitsListStatusesFilterBuilder builder() {
        return new GitLabProjectCommitsListStatusesFilterBuilder();
    }

    public static GitLabProjectCommitsListStatusesFilterBuilder builder(final GitLabProjectCommitsListStatusesFilter from) {
        return new GitLabProjectCommitsListStatusesFilterBuilder()
                .ref(from.ref())
                .stage(from.stage())
                .name(from.name())
                .pipelineId(from.pipelineId())
                .all(from.all())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectCommitsListStatusesFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder stage(final String stage) {
        this.stage = stage;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder pipelineId(final Long pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder all(final Boolean all) {
        this.all = all;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder orderBy(final GitLabProjectCommitsListStatusesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilterBuilder sort(final GitLabProjectCommitsListStatusesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectCommitsListStatusesFilter build() {
        return new GitLabProjectCommitsListStatusesFilter(ref, stage, name, pipelineId, all, orderBy, sort);
    }
}
