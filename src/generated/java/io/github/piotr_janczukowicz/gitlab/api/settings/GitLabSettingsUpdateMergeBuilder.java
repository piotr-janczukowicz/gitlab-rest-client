package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateMergeBuilder {

    private Integer mergeRequestNotesIndexUnauthenticatedLimit;
    private Integer mergeRequestsCreateLimit;
    private Integer mergeRequestsMergeRefLimit;
    private Integer mergeRequestsRebaseLimit;
    private Integer mergeRequestsReadDiffsLimit;
    private Integer mergeTrainRemovalLimitPerUser;
    private String mergeRequestDiffDownloadRequestLimit;
    private String mergeRequestsUpdateLimit;
    private String mergeRequestDiffsPageRequestLimit;
    private String mergeRequestDiffResourcesRequestLimit;
    private Integer mergeRequestBranchesAutocompleteRequestLimit;
    private Integer mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit;
    private Integer mergeRequestClosesIssuesRequestLimit;

    private GitLabSettingsUpdateMergeBuilder() {}

    public static GitLabSettingsUpdateMergeBuilder builder() {
        return new GitLabSettingsUpdateMergeBuilder();
    }

    public static GitLabSettingsUpdateMergeBuilder builder(final GitLabSettingsUpdateMerge from) {
        return new GitLabSettingsUpdateMergeBuilder()
                .mergeRequestNotesIndexUnauthenticatedLimit(from.mergeRequestNotesIndexUnauthenticatedLimit())
                .mergeRequestsCreateLimit(from.mergeRequestsCreateLimit())
                .mergeRequestsMergeRefLimit(from.mergeRequestsMergeRefLimit())
                .mergeRequestsRebaseLimit(from.mergeRequestsRebaseLimit())
                .mergeRequestsReadDiffsLimit(from.mergeRequestsReadDiffsLimit())
                .mergeTrainRemovalLimitPerUser(from.mergeTrainRemovalLimitPerUser())
                .mergeRequestDiffDownloadRequestLimit(from.mergeRequestDiffDownloadRequestLimit())
                .mergeRequestsUpdateLimit(from.mergeRequestsUpdateLimit())
                .mergeRequestDiffsPageRequestLimit(from.mergeRequestDiffsPageRequestLimit())
                .mergeRequestDiffResourcesRequestLimit(from.mergeRequestDiffResourcesRequestLimit())
                .mergeRequestBranchesAutocompleteRequestLimit(from.mergeRequestBranchesAutocompleteRequestLimit())
                .mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit(from.mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit())
                .mergeRequestClosesIssuesRequestLimit(from.mergeRequestClosesIssuesRequestLimit());
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestNotesIndexUnauthenticatedLimit(final Integer mergeRequestNotesIndexUnauthenticatedLimit) {
        this.mergeRequestNotesIndexUnauthenticatedLimit = mergeRequestNotesIndexUnauthenticatedLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestsCreateLimit(final Integer mergeRequestsCreateLimit) {
        this.mergeRequestsCreateLimit = mergeRequestsCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestsMergeRefLimit(final Integer mergeRequestsMergeRefLimit) {
        this.mergeRequestsMergeRefLimit = mergeRequestsMergeRefLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestsRebaseLimit(final Integer mergeRequestsRebaseLimit) {
        this.mergeRequestsRebaseLimit = mergeRequestsRebaseLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestsReadDiffsLimit(final Integer mergeRequestsReadDiffsLimit) {
        this.mergeRequestsReadDiffsLimit = mergeRequestsReadDiffsLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeTrainRemovalLimitPerUser(final Integer mergeTrainRemovalLimitPerUser) {
        this.mergeTrainRemovalLimitPerUser = mergeTrainRemovalLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestDiffDownloadRequestLimit(final String mergeRequestDiffDownloadRequestLimit) {
        this.mergeRequestDiffDownloadRequestLimit = mergeRequestDiffDownloadRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestsUpdateLimit(final String mergeRequestsUpdateLimit) {
        this.mergeRequestsUpdateLimit = mergeRequestsUpdateLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestDiffsPageRequestLimit(final String mergeRequestDiffsPageRequestLimit) {
        this.mergeRequestDiffsPageRequestLimit = mergeRequestDiffsPageRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestDiffResourcesRequestLimit(final String mergeRequestDiffResourcesRequestLimit) {
        this.mergeRequestDiffResourcesRequestLimit = mergeRequestDiffResourcesRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestBranchesAutocompleteRequestLimit(final Integer mergeRequestBranchesAutocompleteRequestLimit) {
        this.mergeRequestBranchesAutocompleteRequestLimit = mergeRequestBranchesAutocompleteRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit(final Integer mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit) {
        this.mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit = mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMergeBuilder mergeRequestClosesIssuesRequestLimit(final Integer mergeRequestClosesIssuesRequestLimit) {
        this.mergeRequestClosesIssuesRequestLimit = mergeRequestClosesIssuesRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateMerge build() {
        return new GitLabSettingsUpdateMerge(mergeRequestNotesIndexUnauthenticatedLimit, mergeRequestsCreateLimit, mergeRequestsMergeRefLimit, mergeRequestsRebaseLimit, mergeRequestsReadDiffsLimit, mergeTrainRemovalLimitPerUser, mergeRequestDiffDownloadRequestLimit, mergeRequestsUpdateLimit, mergeRequestDiffsPageRequestLimit, mergeRequestDiffResourcesRequestLimit, mergeRequestBranchesAutocompleteRequestLimit, mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit, mergeRequestClosesIssuesRequestLimit);
    }
}
