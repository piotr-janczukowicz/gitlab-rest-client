package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabOfflineTransfersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabOfflineTransfersApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabOfflineTransfersApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabOfflineTransfersApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabOfflineTransfersApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/offline_exports",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json")
                                + "]")
                        .header("Link", "<" + base + "/api/v4/offline_exports?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabImportOfflineExport.class, "import-offline-export.json") + "]"));

        final List<GitLabImportOfflineExport> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        OfflineTransfersCatalogFixtures.importOfflineExport(),
                        OfflineTransfersCatalogFixtures.importOfflineExport());
        HTTP.verifyRequested(GET, "/api/v4/offline_exports", 2);
    }

    @Test
    void createExports_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/offline_exports", GitLabApiStubSupport.noContent());

        run(api -> api.createExports(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload()));

        HTTP.verifyRequested(POST, "/api/v4/offline_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/offline_exports",
                GitLabApiStubSupport.json(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload()));
        HTTP.verifyHeader(POST, "/api/v4/offline_exports", "Content-Type", "application/json");
    }

    @Test
    void createExports_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/offline_exports", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabOfflineTransfersApi> request =
                api -> api.createExports(OfflineTransfersCatalogFixtures.offlineTransfersCreateExportsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/offline_exports");
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/offline_exports/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.call(3_000_000_000L));

        HTTP.verifyRequested(GET, "/api/v4/offline_exports/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/offline_exports/3000000000");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/offline_exports/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabOfflineTransfersApi> request = api -> api.call(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/offline_exports/3000000000");
    }

    @Test
    void createImports_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/offline_imports",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabBulkImport.class, "bulk-import.json")));

        final GitLabBulkImport result =
                call(api -> api.createImports(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.bulkImport());
        HTTP.verifyRequested(POST, "/api/v4/offline_imports");
        HTTP.verifyBody(
                POST,
                "/api/v4/offline_imports",
                GitLabApiStubSupport.json(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload()));
        HTTP.verifyHeader(POST, "/api/v4/offline_imports", "Content-Type", "application/json");
    }

    @Test
    void createImports_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/offline_imports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabOfflineTransfersApi, Object> request =
                api -> api.createImports(OfflineTransfersCatalogFixtures.offlineTransfersCreateImportsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/offline_imports");
    }
}
