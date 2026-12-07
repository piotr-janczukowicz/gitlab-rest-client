package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOfflineTransfersListExportsFilterBuilder {

    private GitLabOfflineTransfersListExportsSort sort;
    private GitLabOfflineTransfersListExportsStatus status;

    private GitLabOfflineTransfersListExportsFilterBuilder() {}

    public static GitLabOfflineTransfersListExportsFilterBuilder builder() {
        return new GitLabOfflineTransfersListExportsFilterBuilder();
    }

    public static GitLabOfflineTransfersListExportsFilterBuilder builder(final GitLabOfflineTransfersListExportsFilter from) {
        return new GitLabOfflineTransfersListExportsFilterBuilder()
                .sort(from.sort())
                .status(from.status());
    }

    public GitLabOfflineTransfersListExportsFilterBuilder sort(final GitLabOfflineTransfersListExportsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOfflineTransfersListExportsFilterBuilder status(final GitLabOfflineTransfersListExportsStatus status) {
        this.status = status;
        return this;
    }

    public GitLabOfflineTransfersListExportsFilter build() {
        return new GitLabOfflineTransfersListExportsFilter(sort, status);
    }
}
