package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOfflineTransfersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabOfflineTransfersApi api() {
        return new GitLabOfflineTransfersApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabOfflineTransfersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listExports_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineExport> page = api().listExports();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_exports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listExports_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineExport> page =
                api().listExports(OfflineTransfersCatalogFixtures.offlineTransfersListExportsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_exports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listExports_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineExport> page = api().listExports(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_exports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listExports_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineExport> page = api().listExports(
                        OfflineTransfersCatalogFixtures.offlineTransfersListExportsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_exports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listExports_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExports((GitLabOfflineTransfersListExportsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExports_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listExports((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listExports_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabOfflineTransfersApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listExports(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createExports_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")));

        final GitLabImportOfflineExport result =
                api().createExports(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/offline_exports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"bucket\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createExports_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createExports(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createExports_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createExports(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")));

        final GitLabImportOfflineExport result = api().cancel(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/offline_exports/3000000000/cancel");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancel_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancel(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")));

        final Optional<GitLabImportOfflineExport> result = api().get(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OfflineTransfersCatalogFixtures.importOfflineExport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_exports/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabImportOfflineExport> result = api().get(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listImports_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineImport.class, "import-offline-import.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineImport> page = api().listImports();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_imports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listImports_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineImport.class, "import-offline-import.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineImport> page =
                api().listImports(OfflineTransfersCatalogFixtures.offlineTransfersListImportsFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_imports");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listImports_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineImport.class, "import-offline-import.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineImport> page = api().listImports(GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_imports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listImports_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabImportOfflineImport.class, "import-offline-import.json")
                                + "]"));

        final GitLabPage<GitLabImportOfflineImport> page = api().listImports(
                        OfflineTransfersCatalogFixtures.offlineTransfersListImportsFilter(),
                        GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OfflineTransfersCatalogFixtures.importOfflineImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/offline_imports");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "asc");
        });
    }

    @Test
    void listImports_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listImports((GitLabOfflineTransfersListImportsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listImports_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listImports((GitLabPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listImports_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabOfflineTransfersApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listImports(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createImports_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result =
                api().createImports(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/offline_imports");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"bucket\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createImports_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createImports(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createImports_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabOfflineTransfersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createImports(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
