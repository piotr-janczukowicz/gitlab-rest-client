package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedMigrationStopPayloadBuilder {

    private GitLabBatchedMigrationStopDatabase database;

    private GitLabBatchedMigrationStopPayloadBuilder() {}

    public static GitLabBatchedMigrationStopPayloadBuilder builder() {
        return new GitLabBatchedMigrationStopPayloadBuilder();
    }

    public static GitLabBatchedMigrationStopPayloadBuilder builder(final GitLabBatchedMigrationStopPayload from) {
        return new GitLabBatchedMigrationStopPayloadBuilder()
                .database(from.database());
    }

    public GitLabBatchedMigrationStopPayloadBuilder database(final GitLabBatchedMigrationStopDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedMigrationStopPayload build() {
        return new GitLabBatchedMigrationStopPayload(database);
    }
}
