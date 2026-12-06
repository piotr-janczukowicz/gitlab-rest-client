package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectPipelinesListFilterBuilder {

    private GitLabProjectPipelinesListSource source;
    private Instant createdBefore;
    private Instant createdAfter;
    private GitLabProjectPipelinesListOrderBy orderBy;
    private GitLabProjectPipelinesListSort sort;
    private String cursor;

    private GitLabProjectPipelinesListFilterBuilder() {}

    public static GitLabProjectPipelinesListFilterBuilder builder() {
        return new GitLabProjectPipelinesListFilterBuilder();
    }

    public static GitLabProjectPipelinesListFilterBuilder builder(final GitLabProjectPipelinesListFilter from) {
        return new GitLabProjectPipelinesListFilterBuilder()
                .source(from.source())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .cursor(from.cursor());
    }

    public GitLabProjectPipelinesListFilterBuilder source(final GitLabProjectPipelinesListSource source) {
        this.source = source;
        return this;
    }

    public GitLabProjectPipelinesListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectPipelinesListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectPipelinesListFilterBuilder orderBy(final GitLabProjectPipelinesListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectPipelinesListFilterBuilder sort(final GitLabProjectPipelinesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPipelinesListFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectPipelinesListFilter build() {
        return new GitLabProjectPipelinesListFilter(source, createdBefore, createdAfter, orderBy, sort, cursor);
    }
}
