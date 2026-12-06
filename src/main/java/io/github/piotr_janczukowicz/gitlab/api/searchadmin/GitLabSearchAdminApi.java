package io.github.piotr_janczukowicz.gitlab.api.searchadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitLabSearchAdminApi extends GitLabResourceApi {
    private static final PathTemplate LIST = PathTemplate.of("/admin/search/migrations");
    private static final PathTemplate GET = PathTemplate.of("/admin/search/migrations/{migration_id}");
    private static final JsonType<List<GitLabSearchMigration>> SEARCH_MIGRATION_LIST_TYPE =
            JsonTypes.listOf(GitLabSearchMigration.class);

    public GitLabSearchAdminApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /admin/search/migrations}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public List<GitLabSearchMigration> list() throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4AdminSearchMigrations");
        return caller.fetch(get(LIST), SEARCH_MIGRATION_LIST_TYPE);
    }

    /**
     * Get ({@code GET /admin/search/migrations/{migration_id}}).
     *
     * @param migrationId the migration id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public Optional<GitLabSearchMigration> get(final String migrationId) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4AdminSearchMigrationsMigrationId");
        requireNotBlank(migrationId, "migrationId");
        return caller.find(get(GET, migrationId), GitLabSearchMigration.class);
    }
}
