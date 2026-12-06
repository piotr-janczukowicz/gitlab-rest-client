package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder {

    private GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration configuration;
    private List<GitLabGroupAndProjectMigrationByDirectTransferCreateEntity> entities;

    private GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder() {}

    public static GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder builder() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder();
    }

    public static GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder builder(final GitLabGroupAndProjectMigrationByDirectTransferCreatePayload from) {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder()
                .configuration(from.configuration())
                .entities(from.entities());
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder configuration(final GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder entities(final List<GitLabGroupAndProjectMigrationByDirectTransferCreateEntity> entities) {
        this.entities = entities;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferCreatePayload build() {
        return new GitLabGroupAndProjectMigrationByDirectTransferCreatePayload(configuration, entities);
    }
}
