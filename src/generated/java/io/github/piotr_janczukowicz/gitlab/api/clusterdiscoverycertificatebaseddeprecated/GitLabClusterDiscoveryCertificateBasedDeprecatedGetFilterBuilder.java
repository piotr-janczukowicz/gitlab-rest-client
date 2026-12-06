package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder {

    private long groupId;

    private GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder() {}

    public static GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder builder() {
        return new GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder();
    }

    public static GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder builder(final GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter from) {
        return new GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder()
                .groupId(from.groupId());
    }

    public GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter build() {
        return new GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter(groupId);
    }
}
