package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingMergeBuilder {

    private String mergeRequestDiffDownloadRequestLimit;
    private String mergeRequestNotesIndexUnauthenticatedLimit;
    private String mergeRequestsCreateLimit;
    private String mergeRequestsMergeRefLimit;
    private String mergeRequestsRebaseLimit;
    private String mergeRequestsReadDiffsLimit;
    private String mergeRequestsUpdateLimit;
    private String mergeRequestDiffsPageRequestLimit;
    private String mergeRequestDiffResourcesRequestLimit;
    private String mergeTrainRemovalLimitPerUser;
    private String mergeRequestBranchesAutocompleteRequestLimit;
    private String mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit;
    private String mergeRequestClosesIssuesRequestLimit;

    private GitLabApplicationSettingMergeBuilder() {}

    public static GitLabApplicationSettingMergeBuilder builder() {
        return new GitLabApplicationSettingMergeBuilder();
    }

    public static GitLabApplicationSettingMergeBuilder builder(final GitLabApplicationSettingMerge from) {
        return new GitLabApplicationSettingMergeBuilder()
                .mergeRequestDiffDownloadRequestLimit(from.mergeRequestDiffDownloadRequestLimit())
                .mergeRequestNotesIndexUnauthenticatedLimit(from.mergeRequestNotesIndexUnauthenticatedLimit())
                .mergeRequestsCreateLimit(from.mergeRequestsCreateLimit())
                .mergeRequestsMergeRefLimit(from.mergeRequestsMergeRefLimit())
                .mergeRequestsRebaseLimit(from.mergeRequestsRebaseLimit())
                .mergeRequestsReadDiffsLimit(from.mergeRequestsReadDiffsLimit())
                .mergeRequestsUpdateLimit(from.mergeRequestsUpdateLimit())
                .mergeRequestDiffsPageRequestLimit(from.mergeRequestDiffsPageRequestLimit())
                .mergeRequestDiffResourcesRequestLimit(from.mergeRequestDiffResourcesRequestLimit())
                .mergeTrainRemovalLimitPerUser(from.mergeTrainRemovalLimitPerUser())
                .mergeRequestBranchesAutocompleteRequestLimit(from.mergeRequestBranchesAutocompleteRequestLimit())
                .mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit(from.mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit())
                .mergeRequestClosesIssuesRequestLimit(from.mergeRequestClosesIssuesRequestLimit());
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestDiffDownloadRequestLimit(final String mergeRequestDiffDownloadRequestLimit) {
        this.mergeRequestDiffDownloadRequestLimit = mergeRequestDiffDownloadRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestNotesIndexUnauthenticatedLimit(final String mergeRequestNotesIndexUnauthenticatedLimit) {
        this.mergeRequestNotesIndexUnauthenticatedLimit = mergeRequestNotesIndexUnauthenticatedLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestsCreateLimit(final String mergeRequestsCreateLimit) {
        this.mergeRequestsCreateLimit = mergeRequestsCreateLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestsMergeRefLimit(final String mergeRequestsMergeRefLimit) {
        this.mergeRequestsMergeRefLimit = mergeRequestsMergeRefLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestsRebaseLimit(final String mergeRequestsRebaseLimit) {
        this.mergeRequestsRebaseLimit = mergeRequestsRebaseLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestsReadDiffsLimit(final String mergeRequestsReadDiffsLimit) {
        this.mergeRequestsReadDiffsLimit = mergeRequestsReadDiffsLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestsUpdateLimit(final String mergeRequestsUpdateLimit) {
        this.mergeRequestsUpdateLimit = mergeRequestsUpdateLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestDiffsPageRequestLimit(final String mergeRequestDiffsPageRequestLimit) {
        this.mergeRequestDiffsPageRequestLimit = mergeRequestDiffsPageRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestDiffResourcesRequestLimit(final String mergeRequestDiffResourcesRequestLimit) {
        this.mergeRequestDiffResourcesRequestLimit = mergeRequestDiffResourcesRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeTrainRemovalLimitPerUser(final String mergeTrainRemovalLimitPerUser) {
        this.mergeTrainRemovalLimitPerUser = mergeTrainRemovalLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestBranchesAutocompleteRequestLimit(final String mergeRequestBranchesAutocompleteRequestLimit) {
        this.mergeRequestBranchesAutocompleteRequestLimit = mergeRequestBranchesAutocompleteRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit(final String mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit) {
        this.mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit = mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMergeBuilder mergeRequestClosesIssuesRequestLimit(final String mergeRequestClosesIssuesRequestLimit) {
        this.mergeRequestClosesIssuesRequestLimit = mergeRequestClosesIssuesRequestLimit;
        return this;
    }

    public GitLabApplicationSettingMerge build() {
        return new GitLabApplicationSettingMerge(mergeRequestDiffDownloadRequestLimit, mergeRequestNotesIndexUnauthenticatedLimit, mergeRequestsCreateLimit, mergeRequestsMergeRefLimit, mergeRequestsRebaseLimit, mergeRequestsReadDiffsLimit, mergeRequestsUpdateLimit, mergeRequestDiffsPageRequestLimit, mergeRequestDiffResourcesRequestLimit, mergeTrainRemovalLimitPerUser, mergeRequestBranchesAutocompleteRequestLimit, mergeRequestBranchesAutocompleteUnauthenticatedRequestLimit, mergeRequestClosesIssuesRequestLimit);
    }
}
