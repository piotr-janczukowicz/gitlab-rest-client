package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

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
class GitLabDuoChatCompletionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static void run(final IoConsumer<GitLabDuoChatCompletionsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabDuoChatCompletionsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void create_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/chat/completions", GitLabApiStubSupport.noContent());

        run(api -> api.create(DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload()));

        HTTP.verifyRequested(POST, "/api/v4/chat/completions");
        HTTP.verifyBody(
                POST,
                "/api/v4/chat/completions",
                GitLabApiStubSupport.json(DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/chat/completions", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/chat/completions", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabDuoChatCompletionsApi> request =
                api -> api.create(DuoChatCompletionsCatalogFixtures.duoChatCompletionsCreatePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/chat/completions");
    }
}
