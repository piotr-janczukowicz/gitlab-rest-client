package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder {

    private String url;
    private String accessToken;

    private GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder() {}

    public static GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder builder() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder();
    }

    public static GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder builder(final GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration from) {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder()
                .url(from.url())
                .accessToken(from.accessToken());
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration build() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration(url, accessToken);
    }
}
