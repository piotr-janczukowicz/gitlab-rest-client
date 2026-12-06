package io.github.piotr_janczukowicz.gitlab.api.authn;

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
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabAuthnApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabAuthnApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabAuthnApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void call_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/iam/userinfo", GitLabApiStubSupport.noContent());

        run(GitLabAuthnApi::call);

        HTTP.verifyRequested(GET, "/api/v4/iam/userinfo");
        HTTP.verifyAbsentBody(GET, "/api/v4/iam/userinfo");
    }

    @Test
    void call_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/iam/userinfo", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabAuthnApi> request = GitLabAuthnApi::call;

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/iam/userinfo");
    }
}
