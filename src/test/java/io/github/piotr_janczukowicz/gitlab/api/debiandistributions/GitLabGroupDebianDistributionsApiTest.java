package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitLabGroupDebianDistributionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabGroupDebianDistributionsApi api() {
        return new GitLabGroupDebianDistributionsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabGroupDebianDistributionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void callPackagesDebianDistsReleaseGpg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsReleaseGpg("group/sub/project", "distribution");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsReleaseGpg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callPackagesDebianDistsReleaseGpg("group/sub/project", "distribution"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsReleaseGpg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPackagesDebianDistsReleaseGpg(value, "distribution"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsRelease("group/sub/project", "distribution");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callPackagesDebianDistsRelease("group/sub/project", "distribution"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPackagesDebianDistsRelease(value, "distribution"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsInrelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsInrelease("group/sub/project", "distribution");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsInrelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callPackagesDebianDistsInrelease("group/sub/project", "distribution"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsInrelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPackagesDebianDistsInrelease(value, "distribution"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages(
                                "group/sub/project", "distribution", "component", "architecture"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages(
                        value, "distribution", "component", "architecture"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void
            callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void
            callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256_shouldThrowNotFound_whenResponseIsNotFound()
                    throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256(
                                "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256(
                        value, "distribution", "component", "architecture", "file_sha256"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsSourceSources_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsSourceSources("group/sub/project", "distribution", "component");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsSourceSources_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().callPackagesDebianDistsSourceSources("group/sub/project", "distribution", "component"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsSourceSources_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.callPackagesDebianDistsSourceSources(value, "distribution", "component"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsSourceByHashSha256_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsSourceByHashSha256(
                        "group/sub/project", "distribution", "component", "file_sha256");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsSourceByHashSha256_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callPackagesDebianDistsSourceByHashSha256(
                        "group/sub/project", "distribution", "component", "file_sha256"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsSourceByHashSha256_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.callPackagesDebianDistsSourceByHashSha256(value, "distribution", "component", "file_sha256"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsBinaryArchitecturePackages_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callPackagesDebianDistsBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsBinaryArchitecturePackages_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPackagesDebianDistsBinaryArchitecturePackages(
                value, "distribution", "component", "architecture"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callPackagesDebianDistsBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callPackagesDebianDistsBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callPackagesDebianDistsBinaryArchitectureByHashSha256_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callPackagesDebianDistsBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callPackagesDebianDistsBinaryArchitectureByHashSha256_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callPackagesDebianDistsBinaryArchitectureByHashSha256(
                value, "distribution", "component", "architecture", "file_sha256"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackagesDebianPool_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().getPackagesDebianPool(
                        "group/sub/project",
                        "distribution",
                        3_000_000_000L,
                        "letter",
                        "package_name",
                        "package_version",
                        "file_name",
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
    void getPackagesDebianPool_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().getPackagesDebianPool(
                        "group/sub/project",
                        "distribution",
                        3_000_000_000L,
                        "letter",
                        "package_name",
                        "package_version",
                        "file_name",
                        target);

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
    void getPackagesDebianPool_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabGroupDebianDistributionsApi api = api();
        final OutputStream out = OutputStream.nullOutputStream();

        final Throwable thrown = catchThrowable(() -> api.getPackagesDebianPool(
                value, "distribution", 3_000_000_000L, "letter", "package_name", "package_version", "file_name", out));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
