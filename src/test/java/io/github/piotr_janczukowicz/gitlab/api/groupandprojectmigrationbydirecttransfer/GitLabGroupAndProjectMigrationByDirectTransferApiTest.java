package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBulkImport;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupAndProjectMigrationByDirectTransferApi api() {
        return new GitLabGroupAndProjectMigrationByDirectTransferApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupAndProjectMigrationByDirectTransferApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]"));

        final GitLabPage<GitLabBulkImport> page = api().list();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]"));

        final GitLabPage<GitLabBulkImport> page = api().list(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]"));

        final GitLabPage<GitLabBulkImport> page = api().list(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitLabBulkImport.class, "bulk-import.json") + "]"));

        final GitLabPage<GitLabBulkImport> page = api().list(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.list((GitLabGroupAndProjectMigrationByDirectTransferListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.list(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result = api().create(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferCreatePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/bulk_imports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"configuration\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferCreatePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEntities_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntities();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports/entities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEntities_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntities(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferListEntitiesFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports/entities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listEntities_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntities(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports/entities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEntities_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntities(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferListEntitiesFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports/entities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listEntities_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEntities((GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEntities_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEntities((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEntities_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listEntities(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final Optional<GitLabBulkImport> result = api().get(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/bulk_imports/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabBulkImport> result = api().get(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listEntitiesByImportId_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntitiesByImportId(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listEntitiesByImportId_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntitiesByImportId(
                        3_000_000_000L,
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportEntityListFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("status", "created");
        });
    }

    @Test
    void listEntitiesByImportId_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page =
                api().listEntitiesByImportId(3_000_000_000L, GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEntitiesByImportId_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json") + "]"));

        final GitLabPage<GitLabBulkImportsEntity> page = api().listEntitiesByImportId(
                        3_000_000_000L,
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportEntityListFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("status", "created");
        });
    }

    @Test
    void listEntitiesByImportId_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listEntitiesByImportId(3_000_000_000L, (GitLabBulkImportEntityListFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEntitiesByImportId_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEntitiesByImportId(3_000_000_000L, (GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEntitiesByImportId_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabGroupAndProjectMigrationByDirectTransferApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listEntitiesByImportId(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEntity_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitLabBulkImportsEntity.class, "bulk-imports-entity.json")));

        final Optional<GitLabBulkImportsEntity> result = api().getEntity(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEntity_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabBulkImportsEntity> result = api().getEntity(3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listEntitiesFailures_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabBulkImportsEntityFailure.class, "bulk-imports-entity-failure.json")
                                + "]"));

        final List<GitLabBulkImportsEntityFailure> result = api().listEntitiesFailures(3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(
                            GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntityFailure());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/bulk_imports/3000000000/entities/3000000000/failures");
        });
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result = api().cancel(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/bulk_imports/3000000000/cancel");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancel(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }
}
