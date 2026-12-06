package io.github.piotr_janczukowicz.gitlab.api.usermoderation;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabUserModerationApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabUserModerationApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabUserModerationApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createApprove_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/users/3000000000/approve", GitLabApiStubSupport.noContent());

        run(api -> api.createApprove(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/approve");
        HTTP.verifyAbsentBody(POST, "/api/v4/users/3000000000/approve");
    }

    @Test
    void createApprove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/approve", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUserModerationApi> request = api -> api.createApprove(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/approve");
    }

    @Test
    void createReject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/users/3000000000/reject", GitLabApiStubSupport.noContent());

        run(api -> api.createReject(3_000_000_000L));

        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/reject");
        HTTP.verifyAbsentBody(POST, "/api/v4/users/3000000000/reject");
    }

    @Test
    void createReject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/users/3000000000/reject", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabUserModerationApi> request = api -> api.createReject(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/users/3000000000/reject");
    }
}
