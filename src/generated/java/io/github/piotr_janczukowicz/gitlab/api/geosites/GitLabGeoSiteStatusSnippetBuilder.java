package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusSnippetBuilder {

    private String snippetRepositoriesCount;
    private String snippetRepositoriesChecksumTotalCount;
    private String snippetRepositoriesChecksummedCount;
    private String snippetRepositoriesChecksumFailedCount;
    private String snippetRepositoriesSyncedCount;
    private String snippetRepositoriesFailedCount;
    private String snippetRepositoriesRegistryCount;
    private String snippetRepositoriesVerificationTotalCount;
    private String snippetRepositoriesVerifiedCount;
    private String snippetRepositoriesVerificationFailedCount;
    private String snippetRepositoriesOldestUnsyncedTime;
    private String snippetRepositoriesSyncedInPercentage;
    private String snippetRepositoriesVerifiedInPercentage;

    private GitLabGeoSiteStatusSnippetBuilder() {}

    public static GitLabGeoSiteStatusSnippetBuilder builder() {
        return new GitLabGeoSiteStatusSnippetBuilder();
    }

    public static GitLabGeoSiteStatusSnippetBuilder builder(final GitLabGeoSiteStatusSnippet from) {
        return new GitLabGeoSiteStatusSnippetBuilder()
                .snippetRepositoriesCount(from.snippetRepositoriesCount())
                .snippetRepositoriesChecksumTotalCount(from.snippetRepositoriesChecksumTotalCount())
                .snippetRepositoriesChecksummedCount(from.snippetRepositoriesChecksummedCount())
                .snippetRepositoriesChecksumFailedCount(from.snippetRepositoriesChecksumFailedCount())
                .snippetRepositoriesSyncedCount(from.snippetRepositoriesSyncedCount())
                .snippetRepositoriesFailedCount(from.snippetRepositoriesFailedCount())
                .snippetRepositoriesRegistryCount(from.snippetRepositoriesRegistryCount())
                .snippetRepositoriesVerificationTotalCount(from.snippetRepositoriesVerificationTotalCount())
                .snippetRepositoriesVerifiedCount(from.snippetRepositoriesVerifiedCount())
                .snippetRepositoriesVerificationFailedCount(from.snippetRepositoriesVerificationFailedCount())
                .snippetRepositoriesOldestUnsyncedTime(from.snippetRepositoriesOldestUnsyncedTime())
                .snippetRepositoriesSyncedInPercentage(from.snippetRepositoriesSyncedInPercentage())
                .snippetRepositoriesVerifiedInPercentage(from.snippetRepositoriesVerifiedInPercentage());
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesCount(final String snippetRepositoriesCount) {
        this.snippetRepositoriesCount = snippetRepositoriesCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesChecksumTotalCount(final String snippetRepositoriesChecksumTotalCount) {
        this.snippetRepositoriesChecksumTotalCount = snippetRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesChecksummedCount(final String snippetRepositoriesChecksummedCount) {
        this.snippetRepositoriesChecksummedCount = snippetRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesChecksumFailedCount(final String snippetRepositoriesChecksumFailedCount) {
        this.snippetRepositoriesChecksumFailedCount = snippetRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesSyncedCount(final String snippetRepositoriesSyncedCount) {
        this.snippetRepositoriesSyncedCount = snippetRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesFailedCount(final String snippetRepositoriesFailedCount) {
        this.snippetRepositoriesFailedCount = snippetRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesRegistryCount(final String snippetRepositoriesRegistryCount) {
        this.snippetRepositoriesRegistryCount = snippetRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesVerificationTotalCount(final String snippetRepositoriesVerificationTotalCount) {
        this.snippetRepositoriesVerificationTotalCount = snippetRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesVerifiedCount(final String snippetRepositoriesVerifiedCount) {
        this.snippetRepositoriesVerifiedCount = snippetRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesVerificationFailedCount(final String snippetRepositoriesVerificationFailedCount) {
        this.snippetRepositoriesVerificationFailedCount = snippetRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesOldestUnsyncedTime(final String snippetRepositoriesOldestUnsyncedTime) {
        this.snippetRepositoriesOldestUnsyncedTime = snippetRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesSyncedInPercentage(final String snippetRepositoriesSyncedInPercentage) {
        this.snippetRepositoriesSyncedInPercentage = snippetRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusSnippetBuilder snippetRepositoriesVerifiedInPercentage(final String snippetRepositoriesVerifiedInPercentage) {
        this.snippetRepositoriesVerifiedInPercentage = snippetRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoSiteStatusSnippet build() {
        return new GitLabGeoSiteStatusSnippet(snippetRepositoriesCount, snippetRepositoriesChecksumTotalCount, snippetRepositoriesChecksummedCount, snippetRepositoriesChecksumFailedCount, snippetRepositoriesSyncedCount, snippetRepositoriesFailedCount, snippetRepositoriesRegistryCount, snippetRepositoriesVerificationTotalCount, snippetRepositoriesVerifiedCount, snippetRepositoriesVerificationFailedCount, snippetRepositoriesOldestUnsyncedTime, snippetRepositoriesSyncedInPercentage, snippetRepositoriesVerifiedInPercentage);
    }
}
