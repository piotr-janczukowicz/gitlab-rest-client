package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDataManagementListFilterBuilder {

    private List<String> identifiers;
    private GitLabDataManagementListChecksumState checksumState;
    private String cursor;
    private GitLabDataManagementListSort sort;

    private GitLabDataManagementListFilterBuilder() {}

    public static GitLabDataManagementListFilterBuilder builder() {
        return new GitLabDataManagementListFilterBuilder();
    }

    public static GitLabDataManagementListFilterBuilder builder(final GitLabDataManagementListFilter from) {
        return new GitLabDataManagementListFilterBuilder()
                .identifiers(from.identifiers())
                .checksumState(from.checksumState())
                .cursor(from.cursor())
                .sort(from.sort());
    }

    public GitLabDataManagementListFilterBuilder identifiers(final List<String> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitLabDataManagementListFilterBuilder checksumState(final GitLabDataManagementListChecksumState checksumState) {
        this.checksumState = checksumState;
        return this;
    }

    public GitLabDataManagementListFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabDataManagementListFilterBuilder sort(final GitLabDataManagementListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabDataManagementListFilter build() {
        return new GitLabDataManagementListFilter(identifiers, checksumState, cursor, sort);
    }
}
