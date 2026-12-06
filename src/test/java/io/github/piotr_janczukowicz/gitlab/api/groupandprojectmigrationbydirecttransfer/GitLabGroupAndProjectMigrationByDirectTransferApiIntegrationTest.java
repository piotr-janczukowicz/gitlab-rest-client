package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImport;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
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
class GitLabGroupAndProjectMigrationByDirectTransferApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupAndProjectMigrationByDirectTransferApi, R> request)
            throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupAndProjectMigrationByDirectTransferApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]")
                        .header("Link", "<" + base + "/api/v4/bulk_imports?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]"));

        final List<GitLabBulkImport> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.bulkImport(), CommonCatalogFixtures.bulkImport());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/bulk_imports",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result = call(api -> api.create(
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
        HTTP.verifyRequested(POST, "/api/v4/bulk_imports");
        HTTP.verifyBody(
                POST,
                "/api/v4/bulk_imports",
                GitLabApiStubSupport.json(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/bulk_imports", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/bulk_imports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupAndProjectMigrationByDirectTransferApi, Object> request = api -> api.create(
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/bulk_imports");
    }

    @Test
    void listEntities_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports/entities",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]")
                        .header("Link", "<" + base + "/api/v4/bulk_imports/entities?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final List<GitLabBulkImportsEntity> items =
                call(api -> api.listEntities().all());

        assertThat(items)
                .containsExactly(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity(),
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/entities", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final Optional<GitLabBulkImport> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.bulkImport());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/bulk_imports/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/bulk_imports/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBulkImport> result = call(api -> api.get(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000");
    }

    @Test
    void listEntitiesByImportId_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports/3000000000/entities",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]")
                        .header("Link", "<" + base + "/api/v4/bulk_imports/3000000000/entities?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final List<GitLabBulkImportsEntity> items =
                call(api -> api.listEntitiesByImportId(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity(),
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000/entities", 2);
    }

    @Test
    void getEntity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports/3000000000/entities/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json")));

        final Optional<GitLabBulkImportsEntity> result = call(api -> api.getEntity(3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000");
    }

    @Test
    void getEntity_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabBulkImportsEntity> result = call(api -> api.getEntity(3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000");
    }

    @Test
    void listEntitiesFailures_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/bulk_imports/3000000000/entities/3000000000/failures",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabBulkImportsEntityFailure.class, "bulk-imports-entity-failure.json")
                        + "]"));

        final List<GitLabBulkImportsEntityFailure> result =
                call(api -> api.listEntitiesFailures(3_000_000_000L, 3_000_000_000L));

        assertThat(result)
                .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntityFailure());
        HTTP.verifyRequested(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000/failures");
        HTTP.verifyAbsentBody(GET, "/api/v4/bulk_imports/3000000000/entities/3000000000/failures");
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/bulk_imports/3000000000/cancel",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result = call(api -> api.cancel(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
        HTTP.verifyRequested(POST, "/api/v4/bulk_imports/3000000000/cancel");
        HTTP.verifyAbsentBody(POST, "/api/v4/bulk_imports/3000000000/cancel");
    }

    @Test
    void cancel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/bulk_imports/3000000000/cancel", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupAndProjectMigrationByDirectTransferApi, Object> request =
                api -> api.cancel(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/bulk_imports/3000000000/cancel");
    }
}
