package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupListBillableMembersFilterBuilder {

    private String search;
    private GitLabGroupListBillableMembersSort sort;

    private GitLabGroupListBillableMembersFilterBuilder() {}

    public static GitLabGroupListBillableMembersFilterBuilder builder() {
        return new GitLabGroupListBillableMembersFilterBuilder();
    }

    public static GitLabGroupListBillableMembersFilterBuilder builder(final GitLabGroupListBillableMembersFilter from) {
        return new GitLabGroupListBillableMembersFilterBuilder()
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabGroupListBillableMembersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListBillableMembersFilterBuilder sort(final GitLabGroupListBillableMembersSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListBillableMembersFilter build() {
        return new GitLabGroupListBillableMembersFilter(search, sort);
    }
}
