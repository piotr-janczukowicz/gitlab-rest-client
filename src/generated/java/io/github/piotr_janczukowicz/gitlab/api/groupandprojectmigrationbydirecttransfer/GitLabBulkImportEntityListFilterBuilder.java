package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBulkImportEntityListFilterBuilder {

    private GitLabBulkImportEntityListStatus status;

    private GitLabBulkImportEntityListFilterBuilder() {}

    public static GitLabBulkImportEntityListFilterBuilder builder() {
        return new GitLabBulkImportEntityListFilterBuilder();
    }

    public static GitLabBulkImportEntityListFilterBuilder builder(final GitLabBulkImportEntityListFilter from) {
        return new GitLabBulkImportEntityListFilterBuilder()
                .status(from.status());
    }

    public GitLabBulkImportEntityListFilterBuilder status(final GitLabBulkImportEntityListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabBulkImportEntityListFilter build() {
        return new GitLabBulkImportEntityListFilter(status);
    }
}
