package io.github.piotr_janczukowicz.gitlab.api.packages;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackage;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackagePipeline;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabProjectPackagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectPackagesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectPackagesApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectPackagesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPackagesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callSwift_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/swift/package_scope/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callSwift("group/sub/project", "package_scope", "package_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/swift/package_scope/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/swift/package_scope/package_name");
    }

    @Test
    void callSwift_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/swift/package_scope/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.callSwift("group/sub/project", "package_scope", "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/swift/package_scope/package_name");
    }

    @Test
    void callRpmRepodata_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/repodata/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callRpmRepodata("group/sub/project", "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/repodata/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/repodata/file_name");
    }

    @Test
    void callRpmRepodata_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/repodata/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.callRpmRepodata("group/sub/project", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/repodata/file_name");
    }

    @Test
    void callRpm_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/3000000000/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callRpm("group/sub/project", 3_000_000_000L, "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/3000000000/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/3000000000/file_name");
    }

    @Test
    void callRpm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/3000000000/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.callRpm("group/sub/project", 3_000_000_000L, "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/3000000000/file_name");
    }

    @Test
    void rpm_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm", GitLabApiStubSupport.noContent());

        run(api -> api.rpm("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm");
    }

    @Test
    void rpm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.rpm("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm");
    }

    @Test
    void authorizeRpm_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeRpm("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/authorize");
    }

    @Test
    void authorizeRpm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/authorize", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.authorizeRpm("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/rpm/authorize");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabPackage.class, "package.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/projects/group%2Fsub%2Fproject/packages?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabPackage.class, "package.json") + "]"));

        final List<GitLabPackage> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.packageValue(), CommonCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabPackage.class, "package.json")));

        final Optional<GitLabPackage> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabPackage> result = call(api -> api.get("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.delete("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000");
    }

    @Test
    void listPipelines_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/pipelines",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPackagePipeline.class, "package-pipeline.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/pipelines?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPackagePipeline.class, "package-pipeline.json") + "]"));

        final List<GitLabPackagePipeline> items = call(
                api -> api.listPipelines("group/sub/project", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.packagePipeline(), CommonCatalogFixtures.packagePipeline());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/pipelines", 2);
    }

    @Test
    void listPackageFiles_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabPackageFile.class, "package-file.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabPackageFile.class, "package-file.json") + "]"));

        final List<GitLabPackageFile> items = call(
                api -> api.listPackageFiles("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(PackagesCatalogFixtures.packageFile(), PackagesCatalogFixtures.packageFile());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files", 2);
    }

    @Test
    void deletePackageFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deletePackageFile("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000");
    }

    @Test
    void deletePackageFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.deletePackageFile("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000");
    }

    @Test
    void getPackageFilesDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getPackageFilesDownload("group/sub/project", 3_000_000_000L, 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
    }

    @Test
    void getPackageFilesDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/3000000000/package_files/3000000000/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.getPackageFilesDownload("group/sub/project", 3_000_000_000L, 3_000_000_000L, target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void callMaven_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/maven/path/file_name", GitLabApiStubSupport.noContent());

        run(api -> api.callMaven("path", "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/packages/maven/path/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/maven/path/file_name");
    }

    @Test
    void callMaven_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/packages/maven/path/file_name", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.callMaven("path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/packages/maven/path/file_name");
    }

    @Test
    void callHelmIndexYaml_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/index.yaml",
                GitLabApiStubSupport.noContent());

        run(api -> api.callHelmIndexYaml("group/sub/project", "channel"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/index.yaml");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/index.yaml");
    }

    @Test
    void callHelmIndexYaml_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/index.yaml",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.callHelmIndexYaml("group/sub/project", "channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/index.yaml");
    }

    @Test
    void getHelmChartsFileNameTgz_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/charts/file_name.tgz",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getHelmChartsFileNameTgz("group/sub/project", "channel", "file_name", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
    }

    @Test
    void getHelmChartsFileNameTgz_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/channel/charts/file_name.tgz",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.getHelmChartsFileNameTgz("group/sub/project", "channel", "file_name", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void authorizeHelmApiChart_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeHelmApiChart("group/sub/project", "channel"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts/authorize");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts/authorize");
    }

    @Test
    void authorizeHelmApiChart_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.authorizeHelmApiChart("group/sub/project", "channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts/authorize");
    }

    @Test
    void createHelmApiChart_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts",
                GitLabApiStubSupport.noContent());

        run(api -> api.createHelmApiChart(
                "group/sub/project",
                "channel",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts");
    }

    @Test
    void createHelmApiChart_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.createHelmApiChart(
                "group/sub/project",
                "channel",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/helm/api/channel/charts");
    }

    @Test
    void authorizeGeneric_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeGeneric(
                "group/sub/project",
                "package_name",
                "package_version",
                "file_name",
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericPayload()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                GitLabApiStubSupport.json(PackagesCatalogFixtures.projectPackagesAuthorizeGenericPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                "Content-Type",
                "application/json");
    }

    @Test
    void authorizeGeneric_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.authorizeGeneric(
                "group/sub/project",
                "package_name",
                "package_version",
                "file_name",
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize");
    }

    @Test
    void authorizeGenericWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeGeneric("group/sub/project", "package_name", "package_version", "file_name"));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize");
    }

    @Test
    void authorizeGenericWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.authorizeGeneric("group/sub/project", "package_name", "package_version", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name/authorize");
    }

    @Test
    void authorizeGenericByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeGenericByPath(
                "group/sub/project",
                "package_name",
                "package_version",
                "path",
                "file_name",
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericByPathPayload()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                GitLabApiStubSupport.json(PackagesCatalogFixtures.projectPackagesAuthorizeGenericByPathPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                "Content-Type",
                "application/json");
    }

    @Test
    void authorizeGenericByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.authorizeGenericByPath(
                "group/sub/project",
                "package_name",
                "package_version",
                "path",
                "file_name",
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericByPathPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize");
    }

    @Test
    void authorizeGenericByPathWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeGenericByPath(
                "group/sub/project", "package_name", "package_version", "path", "file_name"));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize");
    }

    @Test
    void authorizeGenericByPathWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api ->
                api.authorizeGenericByPath("group/sub/project", "package_name", "package_version", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name/authorize");
    }

    @Test
    void callGeneric_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callGeneric("group/sub/project", "package_name", "package_version", "file_name"));

        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name",
                "download_mode");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name");
    }

    @Test
    void callGeneric_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request =
                api -> api.callGeneric("group/sub/project", "package_name", "package_version", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name");
    }

    @Test
    void updateGeneric_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateGeneric(
                "group/sub/project",
                "package_name",
                "package_version",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name");
    }

    @Test
    void updateGeneric_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.updateGeneric(
                "group/sub/project",
                "package_name",
                "package_version",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/file_name");
    }

    @Test
    void callGenericByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callGenericByPath("group/sub/project", "package_name", "package_version", "path", "file_name"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name");
        HTTP.verifyNoQueryParam(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name",
                "download_mode");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name");
    }

    @Test
    void callGenericByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api ->
                api.callGenericByPath("group/sub/project", "package_name", "package_version", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name");
    }

    @Test
    void updateGenericByPath_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateGenericByPath(
                "group/sub/project",
                "package_name",
                "package_version",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name");
    }

    @Test
    void updateGenericByPath_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.updateGenericByPath(
                "group/sub/project",
                "package_name",
                "package_version",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/generic/package_name/package_version/path/file_name");
    }

    @Test
    void callCargoConfigJson_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/config.json",
                GitLabApiStubSupport.noContent());

        run(api -> api.callCargoConfigJson("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/config.json");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/config.json");
    }

    @Test
    void callCargoConfigJson_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/config.json",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.callCargoConfigJson("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/config.json");
    }

    @Test
    void getCargoV1_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/1/package_name",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getCargoV1("group/sub/project", "package_name"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/1/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/1/package_name");
    }

    @Test
    void getCargoV2_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/2/package_name",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getCargoV2("group/sub/project", "package_name"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/2/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/2/package_name");
    }

    @Test
    void getCargoV3_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/3/first_char/package_name",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getCargoV3("group/sub/project", "first_char", "package_name"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/3/first_char/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/3/first_char/package_name");
    }

    @Test
    void getCargo_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/prefix_1/prefix_2/package_name",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.getCargo("group/sub/project", "prefix_1", "prefix_2", "package_name"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/prefix_1/prefix_2/package_name");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/prefix_1/prefix_2/package_name");
    }

    @Test
    void getCargoDownload_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/package_name/package_version/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getCargoDownload("group/sub/project", "package_name", "package_version", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
    }

    @Test
    void getCargoDownload_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/package_name/package_version/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written =
                call(api -> api.getCargoDownload("group/sub/project", "package_name", "package_version", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void newCargoApiV1Crate_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/api/v1/crates/new",
                GitLabApiStubSupport.noContent());

        run(api -> api.newCargoApiV1Crate(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/api/v1/crates/new");
    }

    @Test
    void newCargoApiV1Crate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/api/v1/crates/new",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPackagesApi> request = api -> api.newCargoApiV1Crate(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/cargo/api/v1/crates/new");
    }
}
