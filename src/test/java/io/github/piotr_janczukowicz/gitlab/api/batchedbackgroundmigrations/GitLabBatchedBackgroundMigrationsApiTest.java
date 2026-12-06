package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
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
class GitLabBatchedBackgroundMigrationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabBatchedBackgroundMigrationsApi api() {
        return new GitLabBatchedBackgroundMigrationsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabBatchedBackgroundMigrationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listAdminBatchedBackgroundOperations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")
                                + "]"));

        final List<GitLabBatchedBackgroundOperation> result = api().listAdminBatchedBackgroundOperations();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/batched_background_operations");
        });
    }

    @Test
    void listAdminBatchedBackgroundOperations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAdminBatchedBackgroundOperations(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final Optional<GitLabBatchedBackgroundOperation> result =
                api().getAdminBatchedBackgroundOperation(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/batched_background_operations/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabBatchedBackgroundOperation> result =
                api().getAdminBatchedBackgroundOperation(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        api().getAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("database", "main");
    }

    @Test
    void getAdminBatchedBackgroundOperation_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAdminBatchedBackgroundOperation(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = api().stopAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_operations/3000000000/stop");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"database\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void stopAdminBatchedBackgroundOperation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void stopAdminBatchedBackgroundOperation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.stopAdminBatchedBackgroundOperation(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopAdminBatchedBackgroundOperationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = api().stopAdminBatchedBackgroundOperation(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_operations/3000000000/stop");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void stopAdminBatchedBackgroundOperationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void restartAdminBatchedBackgroundOperation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = api().restartAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_operations/3000000000/restart");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"database\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void restartAdminBatchedBackgroundOperation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().restartAdminBatchedBackgroundOperation(
                        3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void restartAdminBatchedBackgroundOperation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.restartAdminBatchedBackgroundOperation(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void restartAdminBatchedBackgroundOperationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundOperation.class, "batched-background-operation.json")));

        final GitLabBatchedBackgroundOperation result = api().restartAdminBatchedBackgroundOperation(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_operations/3000000000/restart");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void restartAdminBatchedBackgroundOperationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().restartAdminBatchedBackgroundOperation(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final Optional<GitLabBatchedBackgroundMigration> result = api().get(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/batched_background_migrations/3000000000");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabBatchedBackgroundMigration> result = api().get(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void get_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        api().get(3_000_000_000L, BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsGetFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("database", "main");
    }

    @Test
    void get_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")
                                + "]"));

        final List<GitLabBatchedBackgroundMigration> result = api().list();
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/admin/batched_background_migrations");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resume_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = api().resume(
                        3_000_000_000L,
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_migrations/3000000000/resume");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"database\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void resume_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().resume(
                        3_000_000_000L,
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void resume_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resume(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resumeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = api().resume(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_migrations/3000000000/resume");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void resumeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().resume(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pause_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = api().pause(
                        3_000_000_000L,
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_migrations/3000000000/pause");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"database\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void pause_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pause(
                        3_000_000_000L,
                        BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void pause_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabBatchedBackgroundMigrationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.pause(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void pauseWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabBatchedBackgroundMigration.class, "batched-background-migration.json")));

        final GitLabBatchedBackgroundMigration result = api().pause(3_000_000_000L);
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/admin/batched_background_migrations/3000000000/pause");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void pauseWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().pause(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }
}
