package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAndProjectMigrationByDirectTransferCreatePayload(
        GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration configuration,
        List<GitLabGroupAndProjectMigrationByDirectTransferCreateEntity> entities) {
    public GitLabGroupAndProjectMigrationByDirectTransferCreatePayload {
        requireNonNull(configuration, "configuration");
        entities = ListUtils.copyOf(entities, "entities");
    }
}
