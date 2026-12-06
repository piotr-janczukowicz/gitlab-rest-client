package io.github.piotr_janczukowicz.gitlab.api.mavenrepository;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectMavenRepositoryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabProjectMavenRepositoryApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectMavenRepositoryApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.call("group/sub/project", "path", "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMavenRepositoryApi> request =
                api -> api.call("group/sub/project", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name");
    }

    @Test
    void update_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.update(
                "group/sub/project",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMavenRepositoryApi> request = api -> api.update(
                "group/sub/project",
                "path",
                "file_name",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name");
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize("group/sub/project", "path", "file_name"));

        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name/authorize");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectMavenRepositoryApi> request =
                api -> api.authorize("group/sub/project", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/packages/maven/path/file_name/authorize");
    }
}
