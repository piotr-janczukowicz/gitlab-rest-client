package io.github.piotr_janczukowicz.gitlab.api.searchadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabSearchAdminApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabSearchAdminApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabSearchAdminApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/search/migrations",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSearchMigration.class, "search-migration.json") + "]"));

        final List<GitLabSearchMigration> result = call(GitLabSearchAdminApi::list);

        assertThat(result).containsExactly(SearchAdminCatalogFixtures.searchMigration());
        HTTP.verifyRequested(GET, "/api/v4/admin/search/migrations");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/search/migrations");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/search/migrations/migration_id",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabSearchMigration.class, "search-migration.json")));

        final Optional<GitLabSearchMigration> result = call(api -> api.get("migration_id"));

        assertThat(result).contains(SearchAdminCatalogFixtures.searchMigration());
        HTTP.verifyRequested(GET, "/api/v4/admin/search/migrations/migration_id");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/search/migrations/migration_id");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/admin/search/migrations/migration_id", GitLabApiStubSupport.notFound());

        final Optional<GitLabSearchMigration> result = call(api -> api.get("migration_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/admin/search/migrations/migration_id");
    }
}
