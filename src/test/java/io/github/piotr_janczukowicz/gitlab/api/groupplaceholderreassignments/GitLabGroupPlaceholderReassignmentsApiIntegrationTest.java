package io.github.piotr_janczukowicz.gitlab.api.groupplaceholderreassignments;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabGroupPlaceholderReassignmentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupPlaceholderReassignmentsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupPlaceholderReassignmentsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupPlaceholderReassignmentsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupPlaceholderReassignmentsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments",
                GitLabApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.get("group/sub/project"));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments");
        HTTP.verifyHeader(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments", "Accept", "text/csv, */*;q=0.1");
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments",
                GitLabApiStubSupport.noContent());

        run(api -> api.create(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupPlaceholderReassignmentsApi> request = api -> api.create(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments");
    }

    @Test
    void authorize_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments/authorize",
                GitLabApiStubSupport.noContent());

        run(api -> api.authorize("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments/authorize");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments/authorize");
    }

    @Test
    void authorize_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments/authorize",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupPlaceholderReassignmentsApi> request = api -> api.authorize("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/placeholder_reassignments/authorize");
    }
}
