package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectDebianPackagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectDebianPackagesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectDebianPackagesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectDebianPackagesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectDebianPackagesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callDistsReleaseGpg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release.gpg",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsReleaseGpg("group/sub/project", "distribution"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release.gpg");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release.gpg");
    }

    @Test
    void callDistsReleaseGpg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release.gpg",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsReleaseGpg("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release.gpg");
    }

    @Test
    void callDistsRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsRelease("group/sub/project", "distribution"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release");
    }

    @Test
    void callDistsRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsRelease("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/Release");
    }

    @Test
    void callDistsInrelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/InRelease",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsInrelease("group/sub/project", "distribution"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/InRelease");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/InRelease");
    }

    @Test
    void callDistsInrelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/InRelease",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsInrelease("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/InRelease");
    }

    @Test
    void callDistsDebianInstallerBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsDebianInstallerBinaryArchitecturePackages(
                "group/sub/project", "distribution", "component", "architecture"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
    }

    @Test
    void callDistsDebianInstallerBinaryArchitecturePackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsDebianInstallerBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
    }

    @Test
    void callDistsDebianInstallerBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsDebianInstallerBinaryArchitectureByHashSha256(
                "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void callDistsDebianInstallerBinaryArchitectureByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsDebianInstallerBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void callDistsSourceSources_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/Sources",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsSourceSources("group/sub/project", "distribution", "component"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/Sources");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/Sources");
    }

    @Test
    void callDistsSourceSources_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/Sources",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsSourceSources("group/sub/project", "distribution", "component");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/Sources");
    }

    @Test
    void callDistsSourceByHashSha256_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsSourceByHashSha256("group/sub/project", "distribution", "component", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
    }

    @Test
    void callDistsSourceByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.callDistsSourceByHashSha256("group/sub/project", "distribution", "component", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
    }

    @Test
    void callDistsBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/Packages",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsBinaryArchitecturePackages(
                "group/sub/project", "distribution", "component", "architecture"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/Packages");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/Packages");
    }

    @Test
    void callDistsBinaryArchitecturePackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/Packages",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request = api -> api.callDistsBinaryArchitecturePackages(
                "group/sub/project", "distribution", "component", "architecture");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/Packages");
    }

    @Test
    void callDistsBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDistsBinaryArchitectureByHashSha256(
                "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void callDistsBinaryArchitectureByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request = api -> api.callDistsBinaryArchitectureByHashSha256(
                "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void getPool_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/pool/distribution/letter/package_name/package_version/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getPool(
                "group/sub/project", "distribution", "letter", "package_name", "package_version", "file_name", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/pool/distribution/letter/package_name/package_version/file_name");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/pool/distribution/letter/package_name/package_version/file_name");
        HTTP.verifyHeader(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/pool/distribution/letter/package_name/package_version/file_name",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getPool_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/pool/distribution/letter/package_name/package_version/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getPool(
                "group/sub/project", "distribution", "letter", "package_name", "package_version", "file_name", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.update(
                "group/sub/project",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request = api -> api.update(
                "group/sub/project",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name");
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize(
                "group/sub/project",
                "file_name",
                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                GitLabApiStubSupport.json(DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                "Content-Type",
                "application/json");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request = api -> api.authorize(
                "group/sub/project",
                "file_name",
                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize");
    }

    @Test
    void authorizeWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize("group/sub/project", "file_name"));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize");
    }

    @Test
    void authorizeWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectDebianPackagesApi> request =
                api -> api.authorize("group/sub/project", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/debian/file_name/authorize");
    }
}
