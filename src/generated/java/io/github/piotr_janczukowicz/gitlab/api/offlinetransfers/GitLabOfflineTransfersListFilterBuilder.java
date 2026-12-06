package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersListFilterBuilder {

    private GitLabOfflineTransfersListSort sort;
    private GitLabOfflineTransfersListStatus status;

    private GitLabOfflineTransfersListFilterBuilder() {}

    public static GitLabOfflineTransfersListFilterBuilder builder() {
        return new GitLabOfflineTransfersListFilterBuilder();
    }

    public static GitLabOfflineTransfersListFilterBuilder builder(final GitLabOfflineTransfersListFilter from) {
        return new GitLabOfflineTransfersListFilterBuilder()
                .sort(from.sort())
                .status(from.status());
    }

    public GitLabOfflineTransfersListFilterBuilder sort(final GitLabOfflineTransfersListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOfflineTransfersListFilterBuilder status(final GitLabOfflineTransfersListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabOfflineTransfersListFilter build() {
        return new GitLabOfflineTransfersListFilter(sort, status);
    }
}
