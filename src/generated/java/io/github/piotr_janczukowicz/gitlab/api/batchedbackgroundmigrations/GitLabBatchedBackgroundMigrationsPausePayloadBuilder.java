package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedBackgroundMigrationsPausePayloadBuilder {

    private GitLabBatchedBackgroundMigrationsPauseDatabase database;

    private GitLabBatchedBackgroundMigrationsPausePayloadBuilder() {}

    public static GitLabBatchedBackgroundMigrationsPausePayloadBuilder builder() {
        return new GitLabBatchedBackgroundMigrationsPausePayloadBuilder();
    }

    public static GitLabBatchedBackgroundMigrationsPausePayloadBuilder builder(final GitLabBatchedBackgroundMigrationsPausePayload from) {
        return new GitLabBatchedBackgroundMigrationsPausePayloadBuilder()
                .database(from.database());
    }

    public GitLabBatchedBackgroundMigrationsPausePayloadBuilder database(final GitLabBatchedBackgroundMigrationsPauseDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedBackgroundMigrationsPausePayload build() {
        return new GitLabBatchedBackgroundMigrationsPausePayload(database);
    }
}
