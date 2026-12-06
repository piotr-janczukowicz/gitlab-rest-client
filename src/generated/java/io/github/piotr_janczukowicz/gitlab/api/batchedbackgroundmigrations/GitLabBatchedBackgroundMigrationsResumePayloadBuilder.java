package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedBackgroundMigrationsResumePayloadBuilder {

    private GitLabBatchedBackgroundMigrationsResumeDatabase database;

    private GitLabBatchedBackgroundMigrationsResumePayloadBuilder() {}

    public static GitLabBatchedBackgroundMigrationsResumePayloadBuilder builder() {
        return new GitLabBatchedBackgroundMigrationsResumePayloadBuilder();
    }

    public static GitLabBatchedBackgroundMigrationsResumePayloadBuilder builder(final GitLabBatchedBackgroundMigrationsResumePayload from) {
        return new GitLabBatchedBackgroundMigrationsResumePayloadBuilder()
                .database(from.database());
    }

    public GitLabBatchedBackgroundMigrationsResumePayloadBuilder database(final GitLabBatchedBackgroundMigrationsResumeDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedBackgroundMigrationsResumePayload build() {
        return new GitLabBatchedBackgroundMigrationsResumePayload(database);
    }
}
