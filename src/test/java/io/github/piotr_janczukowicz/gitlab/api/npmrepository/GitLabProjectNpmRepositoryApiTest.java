package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectNpmRepositoryApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectNpmRepositoryApi api() {
        return new GitLabProjectNpmRepositoryApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectNpmRepositoryApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getProjectPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result =
                api().getProjectPackageDistTags("group/sub/project", "package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getProjectPackageDistTags_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackageTag> result =
                api().getProjectPackageDistTags("group/sub/project", "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProjectPackageDistTags_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProjectPackageDistTags(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateProjectPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateProjectPackageDistTag("group/sub/project", "package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateProjectPackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateProjectPackageDistTag("group/sub/project", "package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateProjectPackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateProjectPackageDistTag(value, "package_name", "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteProjectPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteProjectPackageDistTag("group/sub/project", "package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteProjectPackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteProjectPackageDistTag("group/sub/project", "package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteProjectPackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteProjectPackageDistTag(value, "package_name", "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkProjectNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkProjectNpmV1SecurityAdvisory("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/advisories/bulk");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void bulkProjectNpmV1SecurityAdvisory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkProjectNpmV1SecurityAdvisory("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkProjectNpmV1SecurityAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkProjectNpmV1SecurityAdvisory(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void quickProjectNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().quickProjectNpmV1SecurityAudit("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/projects/group%2Fsub%2Fproject/packages/npm/-/npm/v1/security/audits/quick");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void quickProjectNpmV1SecurityAudit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().quickProjectNpmV1SecurityAudit("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void quickProjectNpmV1SecurityAudit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.quickProjectNpmV1SecurityAudit(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().call("group/sub/project", "package_name", "file_name");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name/-/file_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void call_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().call("group/sub/project", "package_name", "file_name"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void call_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.call(value, "package_name", "file_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = api().getProject("group/sub/project", "package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getProject_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackage> result = api().getProject("group/sub/project", "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProject_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProject(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getProjectLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://gitlab.example.test/files/1"));

        final Optional<URI> location = api().getProjectLocation("group/sub/project", "package_name");

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getProjectLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final Optional<URI> location = api().getProjectLocation("group/sub/project", "package_name");

        assertThat(location).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getProjectLocation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getProjectLocation(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().update(
                        "group/sub/project",
                        "package_name",
                        MultipartFormData.builder().text("field", "value").build());

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/projects/group%2Fsub%2Fproject/packages/npm/package_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).contains("name=\"field\"");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update(
                        "group/sub/project",
                        "package_name",
                        MultipartFormData.builder().text("field", "value").build()));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();
        final MultipartFormData form =
                MultipartFormData.builder().text("field", "value").build();

        final Throwable thrown = catchThrowable(() -> api.update(value, "package_name", form));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result = api().getPackageDistTags("package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/packages/npm/-/package/package_name/dist-tags");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPackageDistTags_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackageTag> result = api().getPackageDistTags("package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPackageDistTags_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPackageDistTags(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updatePackageDistTag("package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("PUT /api/v4/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updatePackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePackageDistTag("package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updatePackageDistTag(value, "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePackageDistTag("package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("DELETE /api/v4/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePackageDistTag("package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePackageDistTag(value, "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkNpmV1SecurityAdvisory();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/packages/npm/-/npm/v1/security/advisories/bulk");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void bulkNpmV1SecurityAdvisory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkNpmV1SecurityAdvisory());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void quickNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().quickNpmV1SecurityAudit();

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("POST /api/v4/packages/npm/-/npm/v1/security/audits/quick");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void quickNpmV1SecurityAudit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().quickNpmV1SecurityAudit());

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = api().get("package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
            softly.assertThat(GitLabApiTestClients.line(request)).isEqualTo("GET /api/v4/packages/npm/package_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackage> result = api().get("package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://gitlab.example.test/files/1"));

        final Optional<URI> location = api().getLocation("package_name");

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final Optional<URI> location = api().getLocation("package_name");

        assertThat(location).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getLocation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getLocation(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("packageName");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGroupPackageDistTags_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackageTag.class, "npm-package-tag.json")));

        final Optional<GitLabNpmPackageTag> result = api().getGroupPackageDistTags("group/sub/project", "package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackageTag());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGroupPackageDistTags_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackageTag> result = api().getGroupPackageDistTags("group/sub/project", "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGroupPackageDistTags_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGroupPackageDistTags(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateGroupPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateGroupPackageDistTag("group/sub/project", "package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateGroupPackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateGroupPackageDistTag("group/sub/project", "package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateGroupPackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateGroupPackageDistTag(value, "package_name", "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteGroupPackageDistTag_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteGroupPackageDistTag("group/sub/project", "package_name", "tag");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/package/package_name/dist-tags/tag");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteGroupPackageDistTag_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteGroupPackageDistTag("group/sub/project", "package_name", "tag"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteGroupPackageDistTag_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteGroupPackageDistTag(value, "package_name", "tag"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void bulkGroupNpmV1SecurityAdvisory_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().bulkGroupNpmV1SecurityAdvisory("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/advisories/bulk");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void bulkGroupNpmV1SecurityAdvisory_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().bulkGroupNpmV1SecurityAdvisory("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void bulkGroupNpmV1SecurityAdvisory_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.bulkGroupNpmV1SecurityAdvisory(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void quickGroupNpmV1SecurityAudit_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().quickGroupNpmV1SecurityAudit("group/sub/project");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo(
                            "POST /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/-/npm/v1/security/audits/quick");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void quickGroupNpmV1SecurityAudit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().quickGroupNpmV1SecurityAudit("group/sub/project"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void quickGroupNpmV1SecurityAudit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.quickGroupNpmV1SecurityAudit(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGroup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitLabNpmPackage.class, "npm-package.json")));

        final Optional<GitLabNpmPackage> result = api().getGroup("group/sub/project", "package_name");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(NpmRepositoryCatalogFixtures.npmPackage());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/groups/group%2Fsub%2Fproject/-/packages/npm/package_name");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGroup_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitLabNpmPackage> result = api().getGroup("group/sub/project", "package_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGroup_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGroup(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGroupLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://gitlab.example.test/files/1"));

        final Optional<URI> location = api().getGroupLocation("group/sub/project", "package_name");

        assertThat(location.map(URI::toString)).contains("https://gitlab.example.test/files/1");
    }

    @Test
    void getGroupLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final Optional<URI> location = api().getGroupLocation("group/sub/project", "package_name");

        assertThat(location).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getGroupLocation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectNpmRepositoryApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getGroupLocation(value, "package_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
