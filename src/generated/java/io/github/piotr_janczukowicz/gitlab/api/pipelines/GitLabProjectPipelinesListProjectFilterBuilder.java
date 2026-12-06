package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectPipelinesListProjectFilterBuilder {

    private GitLabProjectPipelinesListProjectScope scope;
    private GitLabPipelineStatus status;
    private String ref;
    private String sha;
    private Boolean yamlErrors;
    private String username;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant createdBefore;
    private Instant createdAfter;
    private GitLabProjectPipelinesListProjectOrderBy orderBy;
    private GitLabProjectPipelinesListProjectSort sort;
    private GitLabProjectPipelinesListProjectSource source;
    private String name;
    private List<Long> iids;
    private List<Long> ids;

    private GitLabProjectPipelinesListProjectFilterBuilder() {}

    public static GitLabProjectPipelinesListProjectFilterBuilder builder() {
        return new GitLabProjectPipelinesListProjectFilterBuilder();
    }

    public static GitLabProjectPipelinesListProjectFilterBuilder builder(final GitLabProjectPipelinesListProjectFilter from) {
        return new GitLabProjectPipelinesListProjectFilterBuilder()
                .scope(from.scope())
                .status(from.status())
                .ref(from.ref())
                .sha(from.sha())
                .yamlErrors(from.yamlErrors())
                .username(from.username())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .source(from.source())
                .name(from.name())
                .iids(from.iids())
                .ids(from.ids());
    }

    public GitLabProjectPipelinesListProjectFilterBuilder scope(final GitLabProjectPipelinesListProjectScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder status(final GitLabPipelineStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder yamlErrors(final Boolean yamlErrors) {
        this.yamlErrors = yamlErrors;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder orderBy(final GitLabProjectPipelinesListProjectOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder sort(final GitLabProjectPipelinesListProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder source(final GitLabProjectPipelinesListProjectSource source) {
        this.source = source;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilterBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectPipelinesListProjectFilter build() {
        return new GitLabProjectPipelinesListProjectFilter(scope, status, ref, sha, yamlErrors, username, updatedBefore, updatedAfter, createdBefore, createdAfter, orderBy, sort, source, name, iids, ids);
    }
}
