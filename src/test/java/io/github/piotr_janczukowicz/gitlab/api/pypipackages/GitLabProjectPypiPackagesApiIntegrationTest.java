package io.github.piotr_janczukowicz.gitlab.api.pypipackages;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectPypiPackagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabProjectPypiPackagesApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectPypiPackagesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void callFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/files/sha256/file_identifier",
                GitLabApiStubSupport.noContent());

        run(api -> api.callFile("group/sub/project", "sha256", "file_identifier"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/files/sha256/file_identifier");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/files/sha256/file_identifier");
    }

    @Test
    void callFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/files/sha256/file_identifier",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPypiPackagesApi> request =
                api -> api.callFile("group/sub/project", "sha256", "file_identifier");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/files/sha256/file_identifier");
    }

    @Test
    void callSimple_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple", GitLabApiStubSupport.noContent());

        run(api -> api.callSimple("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple");
    }

    @Test
    void callSimple_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPypiPackagesApi> request = api -> api.callSimple("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple");
    }

    @Test
    void callSimpleByPackageName_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callSimpleByPackageName("group/sub/project", "package_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple/package_name");
    }

    @Test
    void callSimpleByPackageName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPypiPackagesApi> request =
                api -> api.callSimpleByPackageName("group/sub/project", "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/simple/package_name");
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi", GitLabApiStubSupport.noContent());

        run(api -> api.create(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPypiPackagesApi> request = api -> api.create(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi");
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectPypiPackagesApi> request = api -> api.authorize("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/packages/pypi/authorize");
    }
}
