package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyManagementListFilterBuilder {

    private String id;

    private GitLabDependencyManagementListFilterBuilder() {}

    public static GitLabDependencyManagementListFilterBuilder builder() {
        return new GitLabDependencyManagementListFilterBuilder();
    }

    public static GitLabDependencyManagementListFilterBuilder builder(final GitLabDependencyManagementListFilter from) {
        return new GitLabDependencyManagementListFilterBuilder()
                .id(from.id());
    }

    public GitLabDependencyManagementListFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDependencyManagementListFilter build() {
        return new GitLabDependencyManagementListFilter(id);
    }
}
