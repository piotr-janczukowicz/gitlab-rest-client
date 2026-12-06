package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectConanV1DistributionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectConanV1DistributionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectConanV1DistributionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectConanV1DistributionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectConanV1DistributionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callProjectV1UsersAuthenticate_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/authenticate",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1UsersAuthenticate("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/authenticate");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/authenticate");
    }

    @Test
    void callProjectV1UsersAuthenticate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/authenticate",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callProjectV1UsersAuthenticate("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/authenticate");
    }

    @Test
    void callProjectV1UsersCheckCredentials_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/check_credentials",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1UsersCheckCredentials("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/check_credentials");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/check_credentials");
    }

    @Test
    void callProjectV1UsersCheckCredentials_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/check_credentials",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callProjectV1UsersCheckCredentials("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/users/check_credentials");
    }

    @Test
    void callProjectV1ConansSearch_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1ConansSearch(
                "group/sub/project", GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter.of("q")));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search", "q", "q");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search", "ignorecase");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search");
    }

    @Test
    void callProjectV1ConansSearch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.callProjectV1ConansSearch(
                "group/sub/project", GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter.of("q"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/search");
    }

    @Test
    void
            callProjectV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void
            callProjectV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callProjectV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                        "group/sub/project", "package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void callProjectV1Ping_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/ping", GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1Ping("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/ping");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/ping");
    }

    @Test
    void callProjectV1Ping_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/ping", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callProjectV1Ping("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/ping");
    }

    @Test
    void getProjectV1ConansPackage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageSnapshot.class, "package-conan-package-snapshot.json")));

        final Optional<GitLabPackageConanPackageSnapshot> result = call(api -> api.getProjectV1ConansPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageSnapshot());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
    }

    @Test
    void getProjectV1ConansPackage_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageSnapshot> result = call(api -> api.getProjectV1ConansPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
    }

    @Test
    void getProjectV1Conan_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeSnapshot.class, "package-conan-recipe-snapshot.json")));

        final Optional<GitLabPackageConanRecipeSnapshot> result = call(api -> api.getProjectV1Conan(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeSnapshot());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void getProjectV1Conan_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeSnapshot> result = call(api -> api.getProjectV1Conan(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void deleteProjectV1Conan_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteProjectV1Conan(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void deleteProjectV1Conan_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.deleteProjectV1Conan(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void getProjectV1ConansPackagesDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageManifest.class, "package-conan-package-manifest.json")));

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getProjectV1ConansPackagesDigest(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
    }

    @Test
    void getProjectV1ConansPackagesDigest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getProjectV1ConansPackagesDigest(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
    }

    @Test
    void getProjectV1ConansDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeManifest.class, "package-conan-recipe-manifest.json")));

        final Optional<GitLabPackageConanRecipeManifest> result = call(api -> api.getProjectV1ConansDigest(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
    }

    @Test
    void getProjectV1ConansDigest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeManifest> result = call(api -> api.getProjectV1ConansDigest(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
    }

    @Test
    void getProjectV1ConansPackagesDownloadUrls_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageManifest.class, "package-conan-package-manifest.json")));

        final Optional<GitLabPackageConanPackageManifest> result =
                call(api -> api.getProjectV1ConansPackagesDownloadUrls(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
    }

    @Test
    void getProjectV1ConansPackagesDownloadUrls_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageManifest> result =
                call(api -> api.getProjectV1ConansPackagesDownloadUrls(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
    }

    @Test
    void getProjectV1ConansDownloadUrls_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeManifest.class, "package-conan-recipe-manifest.json")));

        final Optional<GitLabPackageConanRecipeManifest> result = call(api -> api.getProjectV1ConansDownloadUrls(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
    }

    @Test
    void getProjectV1ConansDownloadUrls_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeManifest> result = call(api -> api.getProjectV1ConansDownloadUrls(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
    }

    @Test
    void createProjectV1ConansPackagesUploadUrl_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanUploadUrls.class, "package-conan-upload-urls.json")));

        final GitLabPackageConanUploadUrls result = call(api -> api.createProjectV1ConansPackagesUploadUrl(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "conan_package_reference"));

        assertThat(result).isEqualTo(ConanV1DistributionsCatalogFixtures.packageConanUploadUrls());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
    }

    @Test
    void createProjectV1ConansPackagesUploadUrl_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectConanV1DistributionsApi, Object> request =
                api -> api.createProjectV1ConansPackagesUploadUrl(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "conan_package_reference");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
    }

    @Test
    void createProjectV1ConansUploadUrl_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanUploadUrls.class, "package-conan-upload-urls.json")));

        final GitLabPackageConanUploadUrls result = call(api -> api.createProjectV1ConansUploadUrl(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEqualTo(ConanV1DistributionsCatalogFixtures.packageConanUploadUrls());
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
    }

    @Test
    void createProjectV1ConansUploadUrl_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectConanV1DistributionsApi, Object> request =
                api -> api.createProjectV1ConansUploadUrl(
                        "group/sub/project", "package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
    }

    @Test
    void callProjectV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void callProjectV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.callProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void updateProjectV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void updateProjectV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.updateProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void authorizeProjectV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
    }

    @Test
    void authorizeProjectV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.authorizeProjectV1FilesExport(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
    }

    @Test
    void callProjectV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void callProjectV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.callProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void updateProjectV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void updateProjectV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.updateProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void authorizeProjectV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
    }

    @Test
    void authorizeProjectV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.authorizeProjectV1FilesPackage(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
    }

    @Test
    void callV1UsersAuthenticate_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/users/authenticate", GitLabApiStubSupport.noContent());

        run(GitLabProjectConanV1DistributionsApi::callV1UsersAuthenticate);

        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/users/authenticate");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/conan/v1/users/authenticate");
    }

    @Test
    void callV1UsersAuthenticate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/users/authenticate", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                GitLabProjectConanV1DistributionsApi::callV1UsersAuthenticate;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/users/authenticate");
    }

    @Test
    void callV1UsersCheckCredentials_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/users/check_credentials", GitLabApiStubSupport.noContent());

        run(GitLabProjectConanV1DistributionsApi::callV1UsersCheckCredentials);

        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/users/check_credentials");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/conan/v1/users/check_credentials");
    }

    @Test
    void callV1UsersCheckCredentials_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/users/check_credentials", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                GitLabProjectConanV1DistributionsApi::callV1UsersCheckCredentials;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/users/check_credentials");
    }

    @Test
    void callV1ConansSearch_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/conans/search", GitLabApiStubSupport.noContent());

        run(api -> api.callV1ConansSearch(GitLabProjectConanV1DistributionsCallV1ConansSearchFilter.of("q")));

        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/conans/search");
        HTTP.verifyQueryParam(GET, "/api/v4/packages/conan/v1/conans/search", "q", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/packages/conan/v1/conans/search", "ignorecase");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/conan/v1/conans/search");
    }

    @Test
    void callV1ConansSearch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/conans/search", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callV1ConansSearch(GitLabProjectConanV1DistributionsCallV1ConansSearchFilter.of("q"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/conans/search");
    }

    @Test
    void
            callV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                "package_name", "package_version", "package_username", "package_channel"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void
            callV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.callV1ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                        "package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void callV1Ping_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/ping", GitLabApiStubSupport.noContent());

        run(GitLabProjectConanV1DistributionsApi::callV1Ping);

        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/ping");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/conan/v1/ping");
    }

    @Test
    void callV1Ping_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/packages/conan/v1/ping", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                GitLabProjectConanV1DistributionsApi::callV1Ping;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/packages/conan/v1/ping");
    }

    @Test
    void getV1ConansPackage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageSnapshot.class, "package-conan-package-snapshot.json")));

        final Optional<GitLabPackageConanPackageSnapshot> result = call(api -> api.getV1ConansPackage(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageSnapshot());
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
    }

    @Test
    void getV1ConansPackage_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageSnapshot> result = call(api -> api.getV1ConansPackage(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference");
    }

    @Test
    void getV1Conan_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeSnapshot.class, "package-conan-recipe-snapshot.json")));

        final Optional<GitLabPackageConanRecipeSnapshot> result =
                call(api -> api.getV1Conan("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeSnapshot());
        HTTP.verifyRequested(
                GET, "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void getV1Conan_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeSnapshot> result =
                call(api -> api.getV1Conan("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void deleteV1Conan_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteV1Conan("package_name", "package_version", "package_username", "package_channel"));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void deleteV1Conan_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request =
                api -> api.deleteV1Conan("package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel");
    }

    @Test
    void getV1ConansPackagesDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageManifest.class, "package-conan-package-manifest.json")));

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getV1ConansPackagesDigest(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
    }

    @Test
    void getV1ConansPackagesDigest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getV1ConansPackagesDigest(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/digest");
    }

    @Test
    void getV1ConansDigest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeManifest.class, "package-conan-recipe-manifest.json")));

        final Optional<GitLabPackageConanRecipeManifest> result = call(
                api -> api.getV1ConansDigest("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
    }

    @Test
    void getV1ConansDigest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeManifest> result = call(
                api -> api.getV1ConansDigest("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/digest");
    }

    @Test
    void getV1ConansPackagesDownloadUrls_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageManifest.class, "package-conan-package-manifest.json")));

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getV1ConansPackagesDownloadUrls(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanPackageManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
    }

    @Test
    void getV1ConansPackagesDownloadUrls_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageManifest> result = call(api -> api.getV1ConansPackagesDownloadUrls(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/download_urls");
    }

    @Test
    void getV1ConansDownloadUrls_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeManifest.class, "package-conan-recipe-manifest.json")));

        final Optional<GitLabPackageConanRecipeManifest> result = call(api ->
                api.getV1ConansDownloadUrls("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV1DistributionsCatalogFixtures.packageConanRecipeManifest());
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
    }

    @Test
    void getV1ConansDownloadUrls_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeManifest> result = call(api ->
                api.getV1ConansDownloadUrls("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/download_urls");
    }

    @Test
    void createV1ConansPackagesUploadUrl_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanUploadUrls.class, "package-conan-upload-urls.json")));

        final GitLabPackageConanUploadUrls result = call(api -> api.createV1ConansPackagesUploadUrl(
                "package_name", "package_version", "package_username", "package_channel", "conan_package_reference"));

        assertThat(result).isEqualTo(ConanV1DistributionsCatalogFixtures.packageConanUploadUrls());
        HTTP.verifyRequested(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
    }

    @Test
    void createV1ConansPackagesUploadUrl_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectConanV1DistributionsApi, Object> request =
                api -> api.createV1ConansPackagesUploadUrl(
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "conan_package_reference");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/packages/conan_package_reference/upload_urls");
    }

    @Test
    void createV1ConansUploadUrl_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanUploadUrls.class, "package-conan-upload-urls.json")));

        final GitLabPackageConanUploadUrls result = call(api ->
                api.createV1ConansUploadUrl("package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEqualTo(ConanV1DistributionsCatalogFixtures.packageConanUploadUrls());
        HTTP.verifyRequested(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
        HTTP.verifyAbsentBody(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
    }

    @Test
    void createV1ConansUploadUrl_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectConanV1DistributionsApi, Object> request = api ->
                api.createV1ConansUploadUrl("package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST,
                "/api/v4/packages/conan/v1/conans/package_name/package_version/package_username/package_channel/upload_urls");
    }

    @Test
    void callV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsCallV1FilesExportFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void callV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.callV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsCallV1FilesExportFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void updateV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void updateV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.updateV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py");
    }

    @Test
    void authorizeV1FilesExport_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
    }

    @Test
    void authorizeV1FilesExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.authorizeV1FilesExport(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/export/conanfile.py/authorize");
    }

    @Test
    void callV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsCallV1FilesPackageFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void callV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.callV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsCallV1FilesPackageFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void updateV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void updateV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.updateV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py");
    }

    @Test
    void authorizeV1FilesPackage_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
    }

    @Test
    void authorizeV1FilesPackage_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV1DistributionsApi> request = api -> api.authorizeV1FilesPackage(
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/packages/conan/v1/files/package_name/package_version/package_username/package_channel/recipe_revision/package/conan_package_reference/package_revision/conanfile.py/authorize");
    }
}
