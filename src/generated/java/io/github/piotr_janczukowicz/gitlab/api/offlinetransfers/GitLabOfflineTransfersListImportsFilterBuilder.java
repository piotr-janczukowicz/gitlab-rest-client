package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersListImportsFilterBuilder {

    private GitLabOfflineTransfersListImportsSort sort;
    private GitLabOfflineTransfersListImportsStatus status;

    private GitLabOfflineTransfersListImportsFilterBuilder() {}

    public static GitLabOfflineTransfersListImportsFilterBuilder builder() {
        return new GitLabOfflineTransfersListImportsFilterBuilder();
    }

    public static GitLabOfflineTransfersListImportsFilterBuilder builder(final GitLabOfflineTransfersListImportsFilter from) {
        return new GitLabOfflineTransfersListImportsFilterBuilder()
                .sort(from.sort())
                .status(from.status());
    }

    public GitLabOfflineTransfersListImportsFilterBuilder sort(final GitLabOfflineTransfersListImportsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOfflineTransfersListImportsFilterBuilder status(final GitLabOfflineTransfersListImportsStatus status) {
        this.status = status;
        return this;
    }

    public GitLabOfflineTransfersListImportsFilter build() {
        return new GitLabOfflineTransfersListImportsFilter(sort, status);
    }
}
