package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupImportAndExportGetExportRelationsStatusVariants;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiSamples;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitLabGroupImportAndExportApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupImportAndExportApi api() {
        return new GitLabGroupImportAndExportApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupImportAndExportApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().authorize();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/groups/import/authorize");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void authorize_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().authorize());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().create(MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("POST /api/v4/groups/import");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getDownload("group/sub/project", out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getDownload("group/sub/project", target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDownload_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getDownload(value, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGroup_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createGroup("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/export");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createGroup_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createGroup("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createGroup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createGroup(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createExportRelation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createExportRelation(
                        "group/sub/project",
                        GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/export_relations");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("\"batched\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createExportRelation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createExportRelation(
                        "group/sub/project",
                        GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void createExportRelation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitLabGroupImportAndExportApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createExportRelation("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createExportRelation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();
        final GitLabGroupImportAndExportCreateExportRelationPayload payload =
                GroupImportAndExportCatalogFixtures.groupImportAndExportCreateExportRelationPayload();

        final Throwable thrown = catchThrowable(() -> api.createExportRelation(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createExportRelationWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createExportRelation("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/groups/group%2Fsub%2Fproject/export_relations");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createExportRelationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createExportRelation("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createExportRelationWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createExportRelation(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExportRelationsDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getExportRelationsDownload(
                        "group/sub/project",
                        GitLabGroupImportAndExportGetExportRelationsDownloadFilter.of("relation"),
                        out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getExportRelationsDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getExportRelationsDownload(
                        "group/sub/project",
                        GitLabGroupImportAndExportGetExportRelationsDownloadFilter.of("relation"),
                        target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept"))
                    .contains("application/octet-stream, */*;q=0.1");
        });
    }

    @Test
    void getExportRelationsDownload_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupImportAndExportApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getExportRelationsDownload("group/sub/project", null, out));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExportRelationsDownload_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();
        final GitLabGroupImportAndExportGetExportRelationsDownloadFilter filter =
                GitLabGroupImportAndExportGetExportRelationsDownloadFilter.of("relation");
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getExportRelationsDownload(value, filter, out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExportRelationsStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabGroupImportAndExportGetExportRelationsStatusVariants.class,
                                "group-import-and-export-get-export-relations-status-variants-as-objects.json")));

        final GitLabGroupImportAndExportGetExportRelationsStatusVariants result =
                api().getExportRelationsStatus("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(GitLabApiSamples.gitLabGroupImportAndExportGetExportRelationsStatusVariants());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/export_relations/status");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExportRelationsStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getExportRelationsStatus("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void getExportRelationsStatus_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitLabGroupImportAndExportGetExportRelationsStatusVariants.class,
                                "group-import-and-export-get-export-relations-status-variants-as-objects.json")));

        api().getExportRelationsStatus(
                        "group/sub/project",
                        GroupImportAndExportCatalogFixtures.groupImportAndExportGetExportRelationsStatusFilter());
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("relation", "relation");
    }

    @Test
    void getExportRelationsStatus_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitLabGroupImportAndExportApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getExportRelationsStatus("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExportRelationsStatus_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupImportAndExportApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getExportRelationsStatus(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
