package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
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
class GitLabGroupDebianDistributionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupDebianDistributionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupDebianDistributionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupDebianDistributionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupDebianDistributionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callPackagesDebianDistsReleaseGpg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsReleaseGpg("group/sub/project", "distribution"));

        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg");
    }

    @Test
    void callPackagesDebianDistsReleaseGpg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsReleaseGpg("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release.gpg");
    }

    @Test
    void callPackagesDebianDistsRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsRelease("group/sub/project", "distribution"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release");
    }

    @Test
    void callPackagesDebianDistsRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsRelease("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/Release");
    }

    @Test
    void callPackagesDebianDistsInrelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsInrelease("group/sub/project", "distribution"));

        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease");
    }

    @Test
    void callPackagesDebianDistsInrelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsInrelease("group/sub/project", "distribution");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/InRelease");
    }

    @Test
    void callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages(
                "group/sub/project", "distribution", "component", "architecture"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
    }

    @Test
    void
            callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsDebianInstallerBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/Packages");
    }

    @Test
    void
            callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256(
                "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void
            callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsDebianInstallerBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/debian-installer/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void callPackagesDebianDistsSourceSources_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsSourceSources("group/sub/project", "distribution", "component"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources");
    }

    @Test
    void callPackagesDebianDistsSourceSources_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsSourceSources("group/sub/project", "distribution", "component");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/Sources");
    }

    @Test
    void callPackagesDebianDistsSourceByHashSha256_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsSourceByHashSha256(
                "group/sub/project", "distribution", "component", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
    }

    @Test
    void callPackagesDebianDistsSourceByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsSourceByHashSha256(
                        "group/sub/project", "distribution", "component", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/source/by-hash/SHA256/file_sha256");
    }

    @Test
    void callPackagesDebianDistsBinaryArchitecturePackages_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsBinaryArchitecturePackages(
                "group/sub/project", "distribution", "component", "architecture"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages");
    }

    @Test
    void callPackagesDebianDistsBinaryArchitecturePackages_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsBinaryArchitecturePackages(
                        "group/sub/project", "distribution", "component", "architecture");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/Packages");
    }

    @Test
    void callPackagesDebianDistsBinaryArchitectureByHashSha256_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesDebianDistsBinaryArchitectureByHashSha256(
                "group/sub/project", "distribution", "component", "architecture", "file_sha256"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void callPackagesDebianDistsBinaryArchitectureByHashSha256_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupDebianDistributionsApi> request =
                api -> api.callPackagesDebianDistsBinaryArchitectureByHashSha256(
                        "group/sub/project", "distribution", "component", "architecture", "file_sha256");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/dists/distribution/component/binary-architecture/by-hash/SHA256/file_sha256");
    }

    @Test
    void getPackagesDebianPool_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/pool/distribution/3000000000/letter/package_name/package_version/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getPackagesDebianPool(
                "group/sub/project",
                "distribution",
                3_000_000_000L,
                "letter",
                "package_name",
                "package_version",
                "file_name",
                out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/pool/distribution/3000000000/letter/package_name/package_version/file_name");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/pool/distribution/3000000000/letter/package_name/package_version/file_name");
        HTTP.verifyHeader(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/pool/distribution/3000000000/letter/package_name/package_version/file_name",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getPackagesDebianPool_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/debian/pool/distribution/3000000000/letter/package_name/package_version/file_name",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getPackagesDebianPool(
                "group/sub/project",
                "distribution",
                3_000_000_000L,
                "letter",
                "package_name",
                "package_version",
                "file_name",
                target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }
}
