package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedMigrationRestartPayloadBuilder {

    private GitLabBatchedMigrationRestartDatabase database;

    private GitLabBatchedMigrationRestartPayloadBuilder() {}

    public static GitLabBatchedMigrationRestartPayloadBuilder builder() {
        return new GitLabBatchedMigrationRestartPayloadBuilder();
    }

    public static GitLabBatchedMigrationRestartPayloadBuilder builder(final GitLabBatchedMigrationRestartPayload from) {
        return new GitLabBatchedMigrationRestartPayloadBuilder()
                .database(from.database());
    }

    public GitLabBatchedMigrationRestartPayloadBuilder database(final GitLabBatchedMigrationRestartDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedMigrationRestartPayload build() {
        return new GitLabBatchedMigrationRestartPayload(database);
    }
}
