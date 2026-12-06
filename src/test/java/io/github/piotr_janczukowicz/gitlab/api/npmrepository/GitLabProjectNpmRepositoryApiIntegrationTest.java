package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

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
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectNpmRepositoryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectNpmRepositoryApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectNpmRepositoryApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectNpmRepositoryApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectNpmRepositoryApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void getProjectPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result =
                call(api -> api.getProjectPackageDistTags("group/sub/project", "package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void getProjectPackageDistTags_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackageTag> result =
                call(api -> api.getProjectPackageDistTags("group/sub/project", "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void updateProjectPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateProjectPackageDistTag("group/sub/project", "package_name", "tag"));

        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void updateProjectPackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.updateProjectPackageDistTag("group/sub/project", "package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deleteProjectPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteProjectPackageDistTag("group/sub/project", "package_name", "tag"));

        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deleteProjectPackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.deleteProjectPackageDistTag("group/sub/project", "package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void bulkProjectNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk",
                GitLabApiStubSupport.noContent());

        run(api -> api.bulkProjectNpmV1SecurityAdvisory("group/sub/project"));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void bulkProjectNpmV1SecurityAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.bulkProjectNpmV1SecurityAdvisory("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void quickProjectNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick",
                GitLabApiStubSupport.noContent());

        run(api -> api.quickProjectNpmV1SecurityAudit("group/sub/project"));

        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void quickProjectNpmV1SecurityAudit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.quickProjectNpmV1SecurityAudit("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.call("group/sub/project", "package_name", "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.call("group/sub/project", "package_name", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name");
    }

    @Test
    void getProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = call(api -> api.getProject("group/sub/project", "package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
    }

    @Test
    void getProject_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackage> result = call(api -> api.getProject("group/sub/project", "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
    }

    @Test
    void getProjectLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name",
                "https://gitlab.example.test/files/1", 302);

        final Optional<URI> location = call(api -> api.getProjectLocation("group/sub/project", "package_name"));

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getProjectLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name", StubHttpServer.status(200));

        final Optional<URI> location = call(api -> api.getProjectLocation("group/sub/project", "package_name"));

        assertThat(location).isEmpty();
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.update(
                "group/sub/project",
                "package_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request = api -> api.update(
                "group/sub/project",
                "package_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
    }

    @Test
    void getPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/npm/-/package/package_name/dist-tags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result = call(api -> api.getPackageDistTags("package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
        HTTP.verifyRequested(GET, "/api/v4/packages/npm/-/package/package_name/dist-tags");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void getPackageDistTags_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/npm/-/package/package_name/dist-tags", GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackageTag> result = call(api -> api.getPackageDistTags("package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void updatePackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag", GitLabApiStubSupport.noContent());

        run(api -> api.updatePackageDistTag("package_name", "tag"));

        HTTP.verifyRequested(PUT, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(PUT, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void updatePackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.updatePackageDistTag("package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deletePackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag", GitLabApiStubSupport.noContent());

        run(api -> api.deletePackageDistTag("package_name", "tag"));

        HTTP.verifyRequested(DELETE, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deletePackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.deletePackageDistTag("package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void bulkNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/packages/npm/-/npm/v1/security/advisories/bulk", GitLabApiStubSupport.noContent());

        run(GitLabProjectNpmRepositoryApi::bulkNpmV1SecurityAdvisory);

        HTTP.verifyRequested(POST, "/api/v4/packages/npm/-/npm/v1/security/advisories/bulk");
        HTTP.verifyAbsentBody(POST, "/api/v4/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void bulkNpmV1SecurityAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/packages/npm/-/npm/v1/security/advisories/bulk", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                GitLabProjectNpmRepositoryApi::bulkNpmV1SecurityAdvisory;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void quickNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/packages/npm/-/npm/v1/security/audits/quick", GitLabApiStubSupport.noContent());

        run(GitLabProjectNpmRepositoryApi::quickNpmV1SecurityAudit);

        HTTP.verifyRequested(POST, "/api/v4/packages/npm/-/npm/v1/security/audits/quick");
        HTTP.verifyAbsentBody(POST, "/api/v4/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void quickNpmV1SecurityAudit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/packages/npm/-/npm/v1/security/audits/quick", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                GitLabProjectNpmRepositoryApi::quickNpmV1SecurityAudit;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/packages/npm/package_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = call(api -> api.get("package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
        HTTP.verifyRequested(GET, "/api/v4/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/packages/npm/package_name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/npm/package_name", GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackage> result = call(api -> api.get("package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/packages/npm/package_name");
    }

    @Test
    void getLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/api/v4/packages/npm/package_name", "https://gitlab.example.test/files/1", 302);

        final Optional<URI> location = call(api -> api.getLocation("package_name"));

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/packages/npm/package_name", StubHttpServer.status(200));

        final Optional<URI> location = call(api -> api.getLocation("package_name"));

        assertThat(location).isEmpty();
    }

    @Test
    void getGroupPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result =
                call(api -> api.getGroupPackageDistTags("group/sub/project", "package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void getGroupPackageDistTags_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackageTag> result =
                call(api -> api.getGroupPackageDistTags("group/sub/project", "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags");
    }

    @Test
    void updateGroupPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.updateGroupPackageDistTag("group/sub/project", "package_name", "tag"));

        HTTP.verifyRequested(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void updateGroupPackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.updateGroupPackageDistTag("group/sub/project", "package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deleteGroupPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteGroupPackageDistTag("group/sub/project", "package_name", "tag"));

        HTTP.verifyRequested(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void deleteGroupPackageDistTag_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.deleteGroupPackageDistTag("group/sub/project", "package_name", "tag");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
    }

    @Test
    void bulkGroupNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk",
                GitLabApiStubSupport.noContent());

        run(api -> api.bulkGroupNpmV1SecurityAdvisory("group/sub/project"));

        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void bulkGroupNpmV1SecurityAdvisory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.bulkGroupNpmV1SecurityAdvisory("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk");
    }

    @Test
    void quickGroupNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick",
                GitLabApiStubSupport.noContent());

        run(api -> api.quickGroupNpmV1SecurityAudit("group/sub/project"));

        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void quickGroupNpmV1SecurityAudit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectNpmRepositoryApi> request =
                api -> api.quickGroupNpmV1SecurityAudit("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick");
    }

    @Test
    void getGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = call(api -> api.getGroup("group/sub/project", "package_name"));

        assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name");
    }

    @Test
    void getGroup_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNpmPackage> result = call(api -> api.getGroup("group/sub/project", "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name");
    }

    @Test
    void getGroupLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name",
                "https://gitlab.example.test/files/1", 302);

        final Optional<URI> location = call(api -> api.getGroupLocation("group/sub/project", "package_name"));

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getGroupLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name", StubHttpServer.status(200));

        final Optional<URI> location = call(api -> api.getGroupLocation("group/sub/project", "package_name"));

        assertThat(location).isEmpty();
    }
}
