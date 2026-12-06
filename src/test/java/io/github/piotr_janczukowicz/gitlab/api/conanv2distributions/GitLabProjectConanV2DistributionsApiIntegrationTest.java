package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectConanV2DistributionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectConanV2DistributionsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectConanV2DistributionsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectConanV2DistributionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectConanV2DistributionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callV2UsersAuthenticate_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/authenticate",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2UsersAuthenticate("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/authenticate");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/authenticate");
    }

    @Test
    void callV2UsersAuthenticate_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/authenticate",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.callV2UsersAuthenticate("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/authenticate");
    }

    @Test
    void callV2UsersCheckCredentials_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/check_credentials",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2UsersCheckCredentials("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/check_credentials");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/check_credentials");
    }

    @Test
    void callV2UsersCheckCredentials_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/check_credentials",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.callV2UsersCheckCredentials("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/users/check_credentials");
    }

    @Test
    void callV2ConansSearch_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2ConansSearch(
                "group/sub/project", GitLabProjectConanV2DistributionsCallV2ConansSearchFilter.of("q")));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search");
        HTTP.verifyQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search", "q", "q");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search", "ignorecase");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search");
    }

    @Test
    void callV2ConansSearch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.callV2ConansSearch(
                "group/sub/project", GitLabProjectConanV2DistributionsCallV2ConansSearchFilter.of("q"));

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/search");
    }

    @Test
    void
            callV2ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/search");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void
            callV2ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.callV2ConansSearchByPackageNameAndPackageVersionAndPackageUsernameAndPackageChannel(
                        "group/sub/project", "package_name", "package_version", "package_username", "package_channel");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/search");
    }

    @Test
    void getV2ConansLatest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/latest",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanRevision.class, "package-conan-revision.json")));

        final Optional<GitLabPackageConanRevision> result = call(api -> api.getV2ConansLatest(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanRevision());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/latest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/latest");
    }

    @Test
    void getV2ConansLatest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/latest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRevision> result = call(api -> api.getV2ConansLatest(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/latest");
    }

    @Test
    void getV2ConansRevisions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanRecipeRevisions.class, "package-conan-recipe-revisions.json")));

        final Optional<GitLabPackageConanRecipeRevisions> result = call(api -> api.getV2ConansRevisions(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanRecipeRevisions());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions");
    }

    @Test
    void getV2ConansRevisions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRecipeRevisions> result = call(api -> api.getV2ConansRevisions(
                "group/sub/project", "package_name", "package_version", "package_username", "package_channel"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions");
    }

    @Test
    void deleteV2ConansRevision_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteV2ConansRevision(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision"));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision");
    }

    @Test
    void deleteV2ConansRevision_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.deleteV2ConansRevision(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision");
    }

    @Test
    void getV2ConansRevisionsFiles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanFilesList.class, "package-conan-files-list.json")));

        final Optional<GitLabPackageConanFilesList> result = call(api -> api.getV2ConansRevisionsFiles(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanFilesList());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files");
    }

    @Test
    void getV2ConansRevisionsFiles_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanFilesList> result = call(api -> api.getV2ConansRevisionsFiles(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files");
    }

    @Test
    void callV2ConansRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py");
    }

    @Test
    void callV2ConansRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.callV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsCallV2ConansRevisionsFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py");
    }

    @Test
    void updateV2ConansRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py");
    }

    @Test
    void updateV2ConansRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.updateV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsUpdateV2ConansRevisionsFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py");
    }

    @Test
    void authorizeV2ConansRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py/authorize");
    }

    @Test
    void authorizeV2ConansRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.authorizeV2ConansRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                GitLabProjectConanV2DistributionsAuthorizeV2ConansRevisionsFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/files/conanfile.py/authorize");
    }

    @Test
    void callV2ConansRevisionsSearch_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/search",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2ConansRevisionsSearch(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/search");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/search");
    }

    @Test
    void callV2ConansRevisionsSearch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/search",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request = api -> api.callV2ConansRevisionsSearch(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/search");
    }

    @Test
    void getV2ConansRevisionsPackagesLatest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/latest",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanRevision.class, "package-conan-revision.json")));

        final Optional<GitLabPackageConanRevision> result = call(api -> api.getV2ConansRevisionsPackagesLatest(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanRevision());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/latest");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/latest");
    }

    @Test
    void getV2ConansRevisionsPackagesLatest_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/latest",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanRevision> result = call(api -> api.getV2ConansRevisionsPackagesLatest(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/latest");
    }

    @Test
    void getV2ConansRevisionsPackagesRevisions_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageConanPackageRevisions.class, "package-conan-package-revisions.json")));

        final Optional<GitLabPackageConanPackageRevisions> result =
                call(api -> api.getV2ConansRevisionsPackagesRevisions(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanPackageRevisions());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions");
    }

    @Test
    void getV2ConansRevisionsPackagesRevisions_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanPackageRevisions> result =
                call(api -> api.getV2ConansRevisionsPackagesRevisions(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions");
    }

    @Test
    void deleteV2ConansRevisionsPackagesRevision_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteV2ConansRevisionsPackagesRevision(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision"));

        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision");
        HTTP.verifyAbsentBody(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision");
    }

    @Test
    void deleteV2ConansRevisionsPackagesRevision_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.deleteV2ConansRevisionsPackagesRevision(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference",
                        "package_revision");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision");
    }

    @Test
    void getV2ConansRevisionsPackagesRevisionsFiles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabPackageConanFilesList.class, "package-conan-files-list.json")));

        final Optional<GitLabPackageConanFilesList> result = call(api -> api.getV2ConansRevisionsPackagesRevisionsFiles(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision"));

        assertThat(result).contains(ConanV2DistributionsCatalogFixtures.packageConanFilesList());
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files");
    }

    @Test
    void getV2ConansRevisionsPackagesRevisionsFiles_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageConanFilesList> result = call(api -> api.getV2ConansRevisionsPackagesRevisionsFiles(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files");
    }

    @Test
    void callV2ConansRevisionsPackagesRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.callV2ConansRevisionsPackagesRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabConanV2PackageFileCallFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py");
    }

    @Test
    void callV2ConansRevisionsPackagesRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.callV2ConansRevisionsPackagesRevisionsFile(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference",
                        "package_revision",
                        GitLabConanV2PackageFileCallFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py");
    }

    @Test
    void updateV2ConansRevisionsPackagesRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateV2ConansRevisionsPackagesRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabConanV2PackageFileUpdateFileName.CONANFILE_PY,
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py");
    }

    @Test
    void updateV2ConansRevisionsPackagesRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.updateV2ConansRevisionsPackagesRevisionsFile(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference",
                        "package_revision",
                        GitLabConanV2PackageFileUpdateFileName.CONANFILE_PY,
                        MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py");
    }

    @Test
    void authorizeV2ConansRevisionsPackagesRevisionsFile_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorizeV2ConansRevisionsPackagesRevisionsFile(
                "group/sub/project",
                "package_name",
                "package_version",
                "package_username",
                "package_channel",
                "recipe_revision",
                "conan_package_reference",
                "package_revision",
                GitLabConanV2PackageFileAuthorizeFileName.CONANFILE_PY));

        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py/authorize");
        HTTP.verifyAbsentBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py/authorize");
    }

    @Test
    void authorizeV2ConansRevisionsPackagesRevisionsFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectConanV2DistributionsApi> request =
                api -> api.authorizeV2ConansRevisionsPackagesRevisionsFile(
                        "group/sub/project",
                        "package_name",
                        "package_version",
                        "package_username",
                        "package_channel",
                        "recipe_revision",
                        "conan_package_reference",
                        "package_revision",
                        GitLabConanV2PackageFileAuthorizeFileName.CONANFILE_PY);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/conan/v2/conans/package_name/package_version/package_username/package_channel/revisions/recipe_revision/packages/conan_package_reference/revisions/package_revision/files/conanfile.py/authorize");
    }
}
