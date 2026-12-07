package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusSnippetBuilder {

    private Integer snippetRepositoriesCount;
    private Integer snippetRepositoriesChecksumTotalCount;
    private Integer snippetRepositoriesChecksummedCount;
    private Integer snippetRepositoriesChecksumFailedCount;
    private Integer snippetRepositoriesSyncedCount;
    private Integer snippetRepositoriesFailedCount;
    private Integer snippetRepositoriesRegistryCount;
    private Integer snippetRepositoriesVerificationTotalCount;
    private Integer snippetRepositoriesVerifiedCount;
    private Integer snippetRepositoriesVerificationFailedCount;
    private Integer snippetRepositoriesOldestUnsyncedTime;
    private String snippetRepositoriesSyncedInPercentage;
    private String snippetRepositoriesVerifiedInPercentage;

    private GitLabGeoNodeStatusSnippetBuilder() {}

    public static GitLabGeoNodeStatusSnippetBuilder builder() {
        return new GitLabGeoNodeStatusSnippetBuilder();
    }

    public static GitLabGeoNodeStatusSnippetBuilder builder(final GitLabGeoNodeStatusSnippet from) {
        return new GitLabGeoNodeStatusSnippetBuilder()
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

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesCount(final Integer snippetRepositoriesCount) {
        this.snippetRepositoriesCount = snippetRepositoriesCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesChecksumTotalCount(final Integer snippetRepositoriesChecksumTotalCount) {
        this.snippetRepositoriesChecksumTotalCount = snippetRepositoriesChecksumTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesChecksummedCount(final Integer snippetRepositoriesChecksummedCount) {
        this.snippetRepositoriesChecksummedCount = snippetRepositoriesChecksummedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesChecksumFailedCount(final Integer snippetRepositoriesChecksumFailedCount) {
        this.snippetRepositoriesChecksumFailedCount = snippetRepositoriesChecksumFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesSyncedCount(final Integer snippetRepositoriesSyncedCount) {
        this.snippetRepositoriesSyncedCount = snippetRepositoriesSyncedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesFailedCount(final Integer snippetRepositoriesFailedCount) {
        this.snippetRepositoriesFailedCount = snippetRepositoriesFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesRegistryCount(final Integer snippetRepositoriesRegistryCount) {
        this.snippetRepositoriesRegistryCount = snippetRepositoriesRegistryCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesVerificationTotalCount(final Integer snippetRepositoriesVerificationTotalCount) {
        this.snippetRepositoriesVerificationTotalCount = snippetRepositoriesVerificationTotalCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesVerifiedCount(final Integer snippetRepositoriesVerifiedCount) {
        this.snippetRepositoriesVerifiedCount = snippetRepositoriesVerifiedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesVerificationFailedCount(final Integer snippetRepositoriesVerificationFailedCount) {
        this.snippetRepositoriesVerificationFailedCount = snippetRepositoriesVerificationFailedCount;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesOldestUnsyncedTime(final Integer snippetRepositoriesOldestUnsyncedTime) {
        this.snippetRepositoriesOldestUnsyncedTime = snippetRepositoriesOldestUnsyncedTime;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesSyncedInPercentage(final String snippetRepositoriesSyncedInPercentage) {
        this.snippetRepositoriesSyncedInPercentage = snippetRepositoriesSyncedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusSnippetBuilder snippetRepositoriesVerifiedInPercentage(final String snippetRepositoriesVerifiedInPercentage) {
        this.snippetRepositoriesVerifiedInPercentage = snippetRepositoriesVerifiedInPercentage;
        return this;
    }

    public GitLabGeoNodeStatusSnippet build() {
        return new GitLabGeoNodeStatusSnippet(snippetRepositoriesCount, snippetRepositoriesChecksumTotalCount, snippetRepositoriesChecksummedCount, snippetRepositoriesChecksumFailedCount, snippetRepositoriesSyncedCount, snippetRepositoriesFailedCount, snippetRepositoriesRegistryCount, snippetRepositoriesVerificationTotalCount, snippetRepositoriesVerifiedCount, snippetRepositoriesVerificationFailedCount, snippetRepositoriesOldestUnsyncedTime, snippetRepositoriesSyncedInPercentage, snippetRepositoriesVerifiedInPercentage);
    }
}
